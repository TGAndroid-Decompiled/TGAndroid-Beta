package defpackage;

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
public final class hzf implements Runnable {
    public final byte a;
    public final cc4 b;

    public hzf(cc4 cc4Var, byte b) {
        this.a = b;
        this.b = cc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final cc4 cc4Var = this.b;
        switch (b) {
            case 0:
                if (!cc4Var.c) {
                    cc4Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (kzf kzfVar : ((HashMap) cc4Var.d).values()) {
                        if (!TextUtils.isEmpty(kzfVar.b) && currentTimeMillis - kzfVar.a <= 604800000) {
                            arrayList.add(0, kzfVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        ArrayList arrayList2 = arrayList;
                                        cc4 cc4Var2 = cc4Var;
                                        switch (b2) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    kzf kzfVar2 = (kzf) arrayList2.get(i);
                                                    ((HashMap) cc4Var2.d).put(kzfVar2.b, kzfVar2);
                                                }
                                                cc4Var2.a = true;
                                                cc4Var2.b = false;
                                                return;
                                            default:
                                                File file = new File(pg4.B(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        ug4.g(e, true);
                                                        cc4Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                jzf jzfVar = new jzf();
                                                jzfVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(jzfVar.getObjectSize());
                                                jzfVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    ug4.g(e2, true);
                                                }
                                                nm.h3(new hzf(cc4Var2, (byte) 2));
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
                            cc4 cc4Var2 = cc4Var;
                            switch (b2) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        kzf kzfVar2 = (kzf) arrayList2.get(i);
                                        ((HashMap) cc4Var2.d).put(kzfVar2.b, kzfVar2);
                                    }
                                    cc4Var2.a = true;
                                    cc4Var2.b = false;
                                    return;
                                default:
                                    File file = new File(pg4.B(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            ug4.g(e, true);
                                            cc4Var2.c = false;
                                            return;
                                        }
                                    }
                                    jzf jzfVar = new jzf();
                                    jzfVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(jzfVar.getObjectSize());
                                    jzfVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        ug4.g(e2, true);
                                    }
                                    nm.h3(new hzf(cc4Var2, (byte) 2));
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                File file = new File(pg4.B(4), "webmetacache.dat");
                if (!file.exists()) {
                    cc4Var.a = true;
                    return;
                }
                final ArrayList arrayList2 = new ArrayList();
                try {
                    SerializedData serializedData = new SerializedData(file);
                    jzf jzfVar = new jzf();
                    jzfVar.readParams(serializedData, true);
                    arrayList2.addAll(jzfVar.a);
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ArrayList arrayList22 = arrayList2;
                        cc4 cc4Var2 = cc4Var;
                        switch (b2) {
                            case 0:
                                for (int i = 0; i < arrayList22.size(); i++) {
                                    kzf kzfVar2 = (kzf) arrayList22.get(i);
                                    ((HashMap) cc4Var2.d).put(kzfVar2.b, kzfVar2);
                                }
                                cc4Var2.a = true;
                                cc4Var2.b = false;
                                return;
                            default:
                                File file2 = new File(pg4.B(4), "webmetacache.dat");
                                if (!file2.exists()) {
                                    try {
                                        file2.createNewFile();
                                    } catch (Exception e2) {
                                        ug4.g(e2, true);
                                        cc4Var2.c = false;
                                        return;
                                    }
                                }
                                jzf jzfVar2 = new jzf();
                                jzfVar2.a.addAll(arrayList22);
                                SerializedData serializedData2 = new SerializedData(jzfVar2.getObjectSize());
                                jzfVar2.serializeToStream(serializedData2);
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    fileOutputStream.write(serializedData2.toByteArray());
                                    fileOutputStream.close();
                                } catch (Exception e22) {
                                    ug4.g(e22, true);
                                }
                                nm.h3(new hzf(cc4Var2, (byte) 2));
                                return;
                        }
                    }
                });
                return;
            default:
                cc4Var.c = false;
                return;
        }
    }
}
