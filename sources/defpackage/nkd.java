package defpackage;

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
public final class nkd implements Runnable {
    public final byte a;
    public final wf4 b;

    public nkd(wf4 wf4Var, byte b) {
        this.a = b;
        this.b = wf4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final wf4 wf4Var = this.b;
        switch (b) {
            case 0:
                if (!wf4Var.c) {
                    wf4Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (qkd qkdVar : ((HashMap) wf4Var.d).values()) {
                        if (!TextUtils.isEmpty(qkdVar.b) && currentTimeMillis - qkdVar.a <= 604800000) {
                            arrayList.add(0, qkdVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        ArrayList arrayList2 = arrayList;
                                        wf4 wf4Var2 = wf4Var;
                                        switch (b2) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    qkd qkdVar2 = (qkd) arrayList2.get(i);
                                                    ((HashMap) wf4Var2.d).put(qkdVar2.b, qkdVar2);
                                                }
                                                wf4Var2.a = true;
                                                wf4Var2.b = false;
                                                return;
                                            default:
                                                File file = new File(mk4.B(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        rk4.g(e, true);
                                                        wf4Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                pkd pkdVar = new pkd();
                                                pkdVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(pkdVar.getObjectSize());
                                                pkdVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    rk4.g(e2, true);
                                                }
                                                cn.g3(new nkd(wf4Var2, (byte) 2));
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
                            wf4 wf4Var2 = wf4Var;
                            switch (b2) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        qkd qkdVar2 = (qkd) arrayList2.get(i);
                                        ((HashMap) wf4Var2.d).put(qkdVar2.b, qkdVar2);
                                    }
                                    wf4Var2.a = true;
                                    wf4Var2.b = false;
                                    return;
                                default:
                                    File file = new File(mk4.B(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            rk4.g(e, true);
                                            wf4Var2.c = false;
                                            return;
                                        }
                                    }
                                    pkd pkdVar = new pkd();
                                    pkdVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(pkdVar.getObjectSize());
                                    pkdVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        rk4.g(e2, true);
                                    }
                                    cn.g3(new nkd(wf4Var2, (byte) 2));
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                File file = new File(mk4.B(4), "webmetacache.dat");
                if (!file.exists()) {
                    wf4Var.a = true;
                    return;
                }
                final ArrayList arrayList2 = new ArrayList();
                try {
                    SerializedData serializedData = new SerializedData(file);
                    pkd pkdVar = new pkd();
                    pkdVar.readParams(serializedData, true);
                    arrayList2.addAll(pkdVar.a);
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ArrayList arrayList22 = arrayList2;
                        wf4 wf4Var2 = wf4Var;
                        switch (b2) {
                            case 0:
                                for (int i = 0; i < arrayList22.size(); i++) {
                                    qkd qkdVar2 = (qkd) arrayList22.get(i);
                                    ((HashMap) wf4Var2.d).put(qkdVar2.b, qkdVar2);
                                }
                                wf4Var2.a = true;
                                wf4Var2.b = false;
                                return;
                            default:
                                File file2 = new File(mk4.B(4), "webmetacache.dat");
                                if (!file2.exists()) {
                                    try {
                                        file2.createNewFile();
                                    } catch (Exception e2) {
                                        rk4.g(e2, true);
                                        wf4Var2.c = false;
                                        return;
                                    }
                                }
                                pkd pkdVar2 = new pkd();
                                pkdVar2.a.addAll(arrayList22);
                                SerializedData serializedData2 = new SerializedData(pkdVar2.getObjectSize());
                                pkdVar2.serializeToStream(serializedData2);
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    fileOutputStream.write(serializedData2.toByteArray());
                                    fileOutputStream.close();
                                } catch (Exception e22) {
                                    rk4.g(e22, true);
                                }
                                cn.g3(new nkd(wf4Var2, (byte) 2));
                                return;
                        }
                    }
                });
                return;
            default:
                wf4Var.c = false;
                return;
        }
    }
}
