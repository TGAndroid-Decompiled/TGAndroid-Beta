package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
public abstract class fkb extends View {
    public static final int a = 0;

    public static void a(int i, iib iibVar) {
        bkb bkbVar;
        if (iibVar != null) {
            try {
                String string = oj7.s1(i).a4.getString("story_privacy2", null);
                if (string == null) {
                    bkbVar = new bkb();
                } else {
                    SerializedData serializedData = new SerializedData(Utilities.v(string));
                    bkbVar = b(serializedData);
                    serializedData.cleanup();
                    if (bkbVar.f.isEmpty() && bkbVar.b.isEmpty()) {
                        bkbVar = new bkb();
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(bkbVar.c);
                        for (ArrayList arrayList : bkbVar.d.values()) {
                            hashSet.addAll(arrayList);
                        }
                        if (!hashSet.isEmpty()) {
                            cm7 a0 = cm7.a0(i);
                            a0.a.b(new ly8(a0, hashSet, i, (byte) 24));
                        }
                    }
                }
            } catch (Exception e) {
                cg4.g(e, true);
                bkbVar = new bkb();
            }
            iibVar.E0 = bkbVar;
            iibVar.F0.clear();
            iibVar.F0.addAll(iibVar.E0.b);
            if (ilc.h(i).p()) {
                iibVar.I0 = oj7.s1(i).a4.getInt("story_period", 86400);
            } else {
                iibVar.I0 = 86400;
            }
        }
    }

    public static bkb b(SerializedData serializedData) {
        boolean z = true;
        int readInt32 = serializedData.readInt32(true);
        if (serializedData.readInt32(true) == 481674261) {
            int readInt322 = serializedData.readInt32(true);
            ArrayList arrayList = new ArrayList(readInt322);
            for (int i = 0; i < readInt322; i++) {
                arrayList.add(TLRPC.InputUser.TLdeserialize(serializedData, serializedData.readInt32(true), true));
            }
            if (serializedData.readInt32(true) == 481674261) {
                int readInt323 = serializedData.readInt32(true);
                ArrayList arrayList2 = new ArrayList(readInt323);
                for (int i2 = 0; i2 < readInt323; i2++) {
                    arrayList2.add(Long.valueOf(serializedData.readInt64(true)));
                }
                if (serializedData.readInt32(true) == 481674261) {
                    int readInt324 = serializedData.readInt32(true);
                    HashMap hashMap = new HashMap();
                    int i3 = 0;
                    while (i3 < readInt324) {
                        long readInt64 = serializedData.readInt64(z);
                        if (serializedData.readInt32(z) == 481674261) {
                            int readInt325 = serializedData.readInt32(z);
                            ArrayList arrayList3 = new ArrayList(readInt325);
                            int i4 = 0;
                            while (i4 < readInt325) {
                                arrayList3.add(Long.valueOf(serializedData.readInt64(z)));
                                i4++;
                                z = true;
                            }
                            hashMap.put(Long.valueOf(readInt64), arrayList3);
                            i3++;
                            z = true;
                        } else {
                            lm4.j("wrong Vector magic in TL_StoryPrivacy (4)");
                            return null;
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.addAll(arrayList2);
                    for (ArrayList arrayList4 : hashMap.values()) {
                        hashSet.addAll(arrayList4);
                    }
                    bkb bkbVar = new bkb(readInt32, arrayList, 0);
                    ArrayList arrayList5 = bkbVar.c;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    HashMap hashMap2 = bkbVar.d;
                    hashMap2.clear();
                    hashMap2.putAll(hashMap);
                    return bkbVar;
                }
                lm4.j("wrong Vector magic in TL_StoryPrivacy (3)");
                return null;
            }
            lm4.j("wrong Vector magic in TL_StoryPrivacy (2)");
            return null;
        }
        lm4.j("wrong Vector magic in TL_StoryPrivacy");
        return null;
    }

    public static void c(SerializedData serializedData, bkb bkbVar) {
        int i = bkbVar.a;
        HashMap hashMap = bkbVar.d;
        ArrayList arrayList = bkbVar.c;
        serializedData.writeInt32(i);
        serializedData.writeInt32(481674261);
        ArrayList arrayList2 = bkbVar.e;
        serializedData.writeInt32(arrayList2.size());
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((TLRPC.InputUser) obj).serializeToStream(serializedData);
        }
        serializedData.writeInt32(481674261);
        serializedData.writeInt32(arrayList.size());
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            serializedData.writeInt64(((Long) obj2).longValue());
        }
        serializedData.writeInt32(481674261);
        serializedData.writeInt32(hashMap.size());
        for (Map.Entry entry : hashMap.entrySet()) {
            serializedData.writeInt64(((Long) entry.getKey()).longValue());
            serializedData.writeInt32(481674261);
            serializedData.writeInt32(((ArrayList) entry.getValue()).size());
            ArrayList arrayList3 = (ArrayList) entry.getValue();
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                serializedData.writeInt64(((Long) obj3).longValue());
            }
        }
    }
}
