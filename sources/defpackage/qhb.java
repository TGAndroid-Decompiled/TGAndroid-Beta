package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
public abstract class qhb extends View {
    public static final int a = 0;

    public static void a(int i, ufb ufbVar) {
        mhb mhbVar;
        if (ufbVar != null) {
            try {
                String string = qh7.s1(i).a4.getString("story_privacy2", null);
                if (string == null) {
                    mhbVar = new mhb();
                } else {
                    SerializedData serializedData = new SerializedData(Utilities.v(string));
                    mhbVar = b(serializedData);
                    serializedData.cleanup();
                    if (mhbVar.f.isEmpty() && mhbVar.b.isEmpty()) {
                        mhbVar = new mhb();
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(mhbVar.c);
                        for (ArrayList arrayList : mhbVar.d.values()) {
                            hashSet.addAll(arrayList);
                        }
                        if (!hashSet.isEmpty()) {
                            gk7 a0 = gk7.a0(i);
                            a0.a.b(new j69(a0, hashSet, i, (byte) 21));
                        }
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
                mhbVar = new mhb();
            }
            ufbVar.E0 = mhbVar;
            ufbVar.F0.clear();
            ufbVar.F0.addAll(ufbVar.E0.b);
            if (uic.h(i).p()) {
                ufbVar.I0 = qh7.s1(i).a4.getInt("story_period", 86400);
            } else {
                ufbVar.I0 = 86400;
            }
        }
    }

    public static mhb b(SerializedData serializedData) {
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
                            ql4.i("wrong Vector magic in TL_StoryPrivacy (4)");
                            return null;
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.addAll(arrayList2);
                    for (ArrayList arrayList4 : hashMap.values()) {
                        hashSet.addAll(arrayList4);
                    }
                    mhb mhbVar = new mhb(readInt32, arrayList, 0);
                    ArrayList arrayList5 = mhbVar.c;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    HashMap hashMap2 = mhbVar.d;
                    hashMap2.clear();
                    hashMap2.putAll(hashMap);
                    return mhbVar;
                }
                ql4.i("wrong Vector magic in TL_StoryPrivacy (3)");
                return null;
            }
            ql4.i("wrong Vector magic in TL_StoryPrivacy (2)");
            return null;
        }
        ql4.i("wrong Vector magic in TL_StoryPrivacy");
        return null;
    }

    public static void c(SerializedData serializedData, mhb mhbVar) {
        int i = mhbVar.a;
        HashMap hashMap = mhbVar.d;
        ArrayList arrayList = mhbVar.c;
        serializedData.writeInt32(i);
        serializedData.writeInt32(481674261);
        ArrayList arrayList2 = mhbVar.e;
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
