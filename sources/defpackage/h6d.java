package defpackage;

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
public final class h6d implements Runnable {
    public final byte a;
    public final na4 b;

    public h6d(na4 na4Var, byte b) {
        this.a = b;
        this.b = na4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final na4 na4Var = this.b;
        switch (b) {
            case 0:
                if (!na4Var.c) {
                    na4Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (k6d k6dVar : ((HashMap) na4Var.d).values()) {
                        if (!TextUtils.isEmpty(k6dVar.b) && currentTimeMillis - k6dVar.a <= 604800000) {
                            arrayList.add(0, k6dVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        ArrayList arrayList2 = arrayList;
                                        na4 na4Var2 = na4Var;
                                        switch (b2) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    k6d k6dVar2 = (k6d) arrayList2.get(i);
                                                    ((HashMap) na4Var2.d).put(k6dVar2.b, k6dVar2);
                                                }
                                                na4Var2.a = true;
                                                na4Var2.b = false;
                                                return;
                                            default:
                                                File file = new File(df4.A(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        if4.g(e, true);
                                                        na4Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                j6d j6dVar = new j6d();
                                                j6dVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(j6dVar.getObjectSize());
                                                j6dVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    if4.g(e2, true);
                                                }
                                                ul.e3(new h6d(na4Var2, (byte) 2));
                                                return;
                                        }
                                    }
                                });
                                return;
                            }
                        }
                    }
                    Utilities.e.b(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            ArrayList arrayList2 = arrayList;
                            na4 na4Var2 = na4Var;
                            switch (b2) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        k6d k6dVar2 = (k6d) arrayList2.get(i);
                                        ((HashMap) na4Var2.d).put(k6dVar2.b, k6dVar2);
                                    }
                                    na4Var2.a = true;
                                    na4Var2.b = false;
                                    return;
                                default:
                                    File file = new File(df4.A(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            if4.g(e, true);
                                            na4Var2.c = false;
                                            return;
                                        }
                                    }
                                    j6d j6dVar = new j6d();
                                    j6dVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(j6dVar.getObjectSize());
                                    j6dVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        if4.g(e2, true);
                                    }
                                    ul.e3(new h6d(na4Var2, (byte) 2));
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                File file = new File(df4.A(4), "webmetacache.dat");
                if (!file.exists()) {
                    na4Var.a = true;
                    return;
                }
                final ArrayList arrayList2 = new ArrayList();
                try {
                    SerializedData serializedData = new SerializedData(file);
                    j6d j6dVar = new j6d();
                    j6dVar.readParams(serializedData, true);
                    arrayList2.addAll(j6dVar.a);
                } catch (Exception e) {
                    if4.g(e, true);
                }
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ArrayList arrayList22 = arrayList2;
                        na4 na4Var2 = na4Var;
                        switch (b2) {
                            case 0:
                                for (int i = 0; i < arrayList22.size(); i++) {
                                    k6d k6dVar2 = (k6d) arrayList22.get(i);
                                    ((HashMap) na4Var2.d).put(k6dVar2.b, k6dVar2);
                                }
                                na4Var2.a = true;
                                na4Var2.b = false;
                                return;
                            default:
                                File file2 = new File(df4.A(4), "webmetacache.dat");
                                if (!file2.exists()) {
                                    try {
                                        file2.createNewFile();
                                    } catch (Exception e2) {
                                        if4.g(e2, true);
                                        na4Var2.c = false;
                                        return;
                                    }
                                }
                                j6d j6dVar2 = new j6d();
                                j6dVar2.a.addAll(arrayList22);
                                SerializedData serializedData2 = new SerializedData(j6dVar2.getObjectSize());
                                j6dVar2.serializeToStream(serializedData2);
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    fileOutputStream.write(serializedData2.toByteArray());
                                    fileOutputStream.close();
                                } catch (Exception e22) {
                                    if4.g(e22, true);
                                }
                                ul.e3(new h6d(na4Var2, (byte) 2));
                                return;
                        }
                    }
                });
                return;
            default:
                na4Var.c = false;
                return;
        }
    }
}
