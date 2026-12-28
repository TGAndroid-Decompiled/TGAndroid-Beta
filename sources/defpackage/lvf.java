package defpackage;

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
public final class lvf implements Runnable {
    public final byte a;
    public final bc4 b;

    public lvf(bc4 bc4Var, byte b) {
        this.a = b;
        this.b = bc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final bc4 bc4Var = this.b;
        switch (b) {
            case 0:
                if (!bc4Var.c) {
                    bc4Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (ovf ovfVar : ((HashMap) bc4Var.d).values()) {
                        if (!TextUtils.isEmpty(ovfVar.b) && currentTimeMillis - ovfVar.a <= 604800000) {
                            arrayList.add(0, ovfVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        ArrayList arrayList2 = arrayList;
                                        bc4 bc4Var2 = bc4Var;
                                        switch (b2) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    ovf ovfVar2 = (ovf) arrayList2.get(i);
                                                    ((HashMap) bc4Var2.d).put(ovfVar2.b, ovfVar2);
                                                }
                                                bc4Var2.a = true;
                                                bc4Var2.b = false;
                                                return;
                                            default:
                                                File file = new File(og4.B(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        tg4.g(e, true);
                                                        bc4Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                nvf nvfVar = new nvf();
                                                nvfVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(nvfVar.getObjectSize());
                                                nvfVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    tg4.g(e2, true);
                                                }
                                                nm.h3(new lvf(bc4Var2, (byte) 2));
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
                            bc4 bc4Var2 = bc4Var;
                            switch (b2) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        ovf ovfVar2 = (ovf) arrayList2.get(i);
                                        ((HashMap) bc4Var2.d).put(ovfVar2.b, ovfVar2);
                                    }
                                    bc4Var2.a = true;
                                    bc4Var2.b = false;
                                    return;
                                default:
                                    File file = new File(og4.B(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            tg4.g(e, true);
                                            bc4Var2.c = false;
                                            return;
                                        }
                                    }
                                    nvf nvfVar = new nvf();
                                    nvfVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(nvfVar.getObjectSize());
                                    nvfVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        tg4.g(e2, true);
                                    }
                                    nm.h3(new lvf(bc4Var2, (byte) 2));
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                File file = new File(og4.B(4), "webmetacache.dat");
                if (!file.exists()) {
                    bc4Var.a = true;
                    return;
                }
                final ArrayList arrayList2 = new ArrayList();
                try {
                    SerializedData serializedData = new SerializedData(file);
                    nvf nvfVar = new nvf();
                    nvfVar.readParams(serializedData, true);
                    arrayList2.addAll(nvfVar.a);
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ArrayList arrayList22 = arrayList2;
                        bc4 bc4Var2 = bc4Var;
                        switch (b2) {
                            case 0:
                                for (int i = 0; i < arrayList22.size(); i++) {
                                    ovf ovfVar2 = (ovf) arrayList22.get(i);
                                    ((HashMap) bc4Var2.d).put(ovfVar2.b, ovfVar2);
                                }
                                bc4Var2.a = true;
                                bc4Var2.b = false;
                                return;
                            default:
                                File file2 = new File(og4.B(4), "webmetacache.dat");
                                if (!file2.exists()) {
                                    try {
                                        file2.createNewFile();
                                    } catch (Exception e2) {
                                        tg4.g(e2, true);
                                        bc4Var2.c = false;
                                        return;
                                    }
                                }
                                nvf nvfVar2 = new nvf();
                                nvfVar2.a.addAll(arrayList22);
                                SerializedData serializedData2 = new SerializedData(nvfVar2.getObjectSize());
                                nvfVar2.serializeToStream(serializedData2);
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    fileOutputStream.write(serializedData2.toByteArray());
                                    fileOutputStream.close();
                                } catch (Exception e22) {
                                    tg4.g(e22, true);
                                }
                                nm.h3(new lvf(bc4Var2, (byte) 2));
                                return;
                        }
                    }
                });
                return;
            default:
                bc4Var.c = false;
                return;
        }
    }
}
