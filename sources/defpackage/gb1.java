package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
public abstract class gb1 extends View {
    public static final int a = 0;
    public static final int b = 0;

    public static void a(int i, fib fibVar) {
        vjb vjbVar;
        if (fibVar != null) {
            try {
                String string = mk7.w1(i).d4.getString("story_privacy2", null);
                if (string == null) {
                    vjbVar = new vjb();
                } else {
                    SerializedData serializedData = new SerializedData(Utilities.w(string));
                    vjbVar = b(serializedData);
                    serializedData.cleanup();
                    if (vjbVar.f.isEmpty() && vjbVar.b.isEmpty()) {
                        vjbVar = new vjb();
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(vjbVar.c);
                        for (ArrayList arrayList : vjbVar.d.values()) {
                            hashSet.addAll(arrayList);
                        }
                        if (!hashSet.isEmpty()) {
                            cn7 c0 = cn7.c0(i);
                            c0.a.b(new n19(c0, hashSet, i, (byte) 23));
                        }
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
                vjbVar = new vjb();
            }
            fibVar.E0 = vjbVar;
            fibVar.F0.clear();
            fibVar.F0.addAll(fibVar.E0.b);
            if (t9f.h(i).p()) {
                fibVar.I0 = mk7.w1(i).d4.getInt("story_period", 86400);
            } else {
                fibVar.I0 = 86400;
            }
        }
    }

    public static vjb b(SerializedData serializedData) {
        boolean z = true;
        int readInt32 = serializedData.readInt32(true);
        if (serializedData.readInt32(true) == 481674261) {
            int readInt322 = serializedData.readInt32(true);
            ArrayList arrayList = new ArrayList(readInt322);
            for (int i = 0; i < readInt322; i++) {
                arrayList.add(sbc.a(serializedData, serializedData.readInt32(true), true));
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
                            gn4.h("wrong Vector magic in TL_StoryPrivacy (4)");
                            return null;
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.addAll(arrayList2);
                    for (ArrayList arrayList4 : hashMap.values()) {
                        hashSet.addAll(arrayList4);
                    }
                    vjb vjbVar = new vjb(readInt32, arrayList, 0);
                    ArrayList arrayList5 = vjbVar.c;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    HashMap hashMap2 = vjbVar.d;
                    hashMap2.clear();
                    hashMap2.putAll(hashMap);
                    return vjbVar;
                }
                gn4.h("wrong Vector magic in TL_StoryPrivacy (3)");
                return null;
            }
            gn4.h("wrong Vector magic in TL_StoryPrivacy (2)");
            return null;
        }
        gn4.h("wrong Vector magic in TL_StoryPrivacy");
        return null;
    }

    public static void c(SerializedData serializedData, vjb vjbVar) {
        int i = vjbVar.a;
        HashMap hashMap = vjbVar.d;
        ArrayList arrayList = vjbVar.c;
        serializedData.writeInt32(i);
        serializedData.writeInt32(481674261);
        ArrayList arrayList2 = vjbVar.e;
        serializedData.writeInt32(arrayList2.size());
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((sbc) obj).serializeToStream(serializedData);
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
