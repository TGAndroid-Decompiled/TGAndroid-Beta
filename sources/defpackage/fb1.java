package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
public abstract class fb1 extends View {
    public static final int a = 0;
    public static final int b = 0;

    public static void a(int i, kgb kgbVar) {
        aib aibVar;
        if (kgbVar != null) {
            try {
                String string = gj7.w1(i).d4.getString("story_privacy2", null);
                if (string == null) {
                    aibVar = new aib();
                } else {
                    SerializedData serializedData = new SerializedData(Utilities.w(string));
                    aibVar = b(serializedData);
                    serializedData.cleanup();
                    if (aibVar.f.isEmpty() && aibVar.b.isEmpty()) {
                        aibVar = new aib();
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(aibVar.c);
                        for (ArrayList arrayList : aibVar.d.values()) {
                            hashSet.addAll(arrayList);
                        }
                        if (!hashSet.isEmpty()) {
                            xl7 b0 = xl7.b0(i);
                            b0.a.b(new wz8(b0, hashSet, i, (byte) 25));
                        }
                    }
                }
            } catch (Exception e) {
                tg4.g(e, true);
                aibVar = new aib();
            }
            kgbVar.E0 = aibVar;
            kgbVar.F0.clear();
            kgbVar.F0.addAll(kgbVar.E0.b);
            if (b6f.h(i).p()) {
                kgbVar.I0 = gj7.w1(i).d4.getInt("story_period", 86400);
            } else {
                kgbVar.I0 = 86400;
            }
        }
    }

    public static aib b(SerializedData serializedData) {
        boolean z = true;
        int readInt32 = serializedData.readInt32(true);
        if (serializedData.readInt32(true) == 481674261) {
            int readInt322 = serializedData.readInt32(true);
            ArrayList arrayList = new ArrayList(readInt322);
            for (int i = 0; i < readInt322; i++) {
                arrayList.add(b9c.a(serializedData, serializedData.readInt32(true), true));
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
                            fn4.g("wrong Vector magic in TL_StoryPrivacy (4)");
                            return null;
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.addAll(arrayList2);
                    for (ArrayList arrayList4 : hashMap.values()) {
                        hashSet.addAll(arrayList4);
                    }
                    aib aibVar = new aib(readInt32, arrayList, 0);
                    ArrayList arrayList5 = aibVar.c;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    HashMap hashMap2 = aibVar.d;
                    hashMap2.clear();
                    hashMap2.putAll(hashMap);
                    return aibVar;
                }
                fn4.g("wrong Vector magic in TL_StoryPrivacy (3)");
                return null;
            }
            fn4.g("wrong Vector magic in TL_StoryPrivacy (2)");
            return null;
        }
        fn4.g("wrong Vector magic in TL_StoryPrivacy");
        return null;
    }

    public static void c(SerializedData serializedData, aib aibVar) {
        int i = aibVar.a;
        HashMap hashMap = aibVar.d;
        ArrayList arrayList = aibVar.c;
        serializedData.writeInt32(i);
        serializedData.writeInt32(481674261);
        ArrayList arrayList2 = aibVar.e;
        serializedData.writeInt32(arrayList2.size());
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((b9c) obj).serializeToStream(serializedData);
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
