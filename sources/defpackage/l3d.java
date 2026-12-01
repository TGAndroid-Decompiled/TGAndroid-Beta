package defpackage;

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
public final class l3d implements Runnable {
    public final byte a;
    public final q94 b;

    public l3d(q94 q94Var, byte b) {
        this.a = b;
        this.b = q94Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final q94 q94Var = this.b;
        switch (b) {
            case 0:
                if (!q94Var.c) {
                    q94Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (o3d o3dVar : ((HashMap) q94Var.d).values()) {
                        if (!TextUtils.isEmpty(o3dVar.b) && currentTimeMillis - o3dVar.a <= 604800000) {
                            arrayList.add(0, o3dVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.c(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        ArrayList arrayList2 = arrayList;
                                        q94 q94Var2 = q94Var;
                                        switch (b2) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    o3d o3dVar2 = (o3d) arrayList2.get(i);
                                                    ((HashMap) q94Var2.d).put(o3dVar2.b, o3dVar2);
                                                }
                                                q94Var2.a = true;
                                                q94Var2.b = false;
                                                return;
                                            default:
                                                File file = new File(vd4.A(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        ae4.g(e, true);
                                                        q94Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                n3d n3dVar = new n3d();
                                                n3dVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(n3dVar.getObjectSize());
                                                n3dVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    ae4.g(e2, true);
                                                }
                                                gl.d3(new l3d(q94Var2, (byte) 2));
                                                return;
                                        }
                                    }
                                });
                                return;
                            }
                        }
                    }
                    Utilities.e.c(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            ArrayList arrayList2 = arrayList;
                            q94 q94Var2 = q94Var;
                            switch (b2) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        o3d o3dVar2 = (o3d) arrayList2.get(i);
                                        ((HashMap) q94Var2.d).put(o3dVar2.b, o3dVar2);
                                    }
                                    q94Var2.a = true;
                                    q94Var2.b = false;
                                    return;
                                default:
                                    File file = new File(vd4.A(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            ae4.g(e, true);
                                            q94Var2.c = false;
                                            return;
                                        }
                                    }
                                    n3d n3dVar = new n3d();
                                    n3dVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(n3dVar.getObjectSize());
                                    n3dVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        ae4.g(e2, true);
                                    }
                                    gl.d3(new l3d(q94Var2, (byte) 2));
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                File file = new File(vd4.A(4), "webmetacache.dat");
                if (!file.exists()) {
                    q94Var.a = true;
                    return;
                }
                final ArrayList arrayList2 = new ArrayList();
                try {
                    SerializedData serializedData = new SerializedData(file);
                    n3d n3dVar = new n3d();
                    n3dVar.readParams(serializedData, true);
                    arrayList2.addAll(n3dVar.a);
                } catch (Exception e) {
                    ae4.g(e, true);
                }
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ArrayList arrayList22 = arrayList2;
                        q94 q94Var2 = q94Var;
                        switch (b2) {
                            case 0:
                                for (int i = 0; i < arrayList22.size(); i++) {
                                    o3d o3dVar2 = (o3d) arrayList22.get(i);
                                    ((HashMap) q94Var2.d).put(o3dVar2.b, o3dVar2);
                                }
                                q94Var2.a = true;
                                q94Var2.b = false;
                                return;
                            default:
                                File file2 = new File(vd4.A(4), "webmetacache.dat");
                                if (!file2.exists()) {
                                    try {
                                        file2.createNewFile();
                                    } catch (Exception e2) {
                                        ae4.g(e2, true);
                                        q94Var2.c = false;
                                        return;
                                    }
                                }
                                n3d n3dVar2 = new n3d();
                                n3dVar2.a.addAll(arrayList22);
                                SerializedData serializedData2 = new SerializedData(n3dVar2.getObjectSize());
                                n3dVar2.serializeToStream(serializedData2);
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    fileOutputStream.write(serializedData2.toByteArray());
                                    fileOutputStream.close();
                                } catch (Exception e22) {
                                    ae4.g(e22, true);
                                }
                                gl.d3(new l3d(q94Var2, (byte) 2));
                                return;
                        }
                    }
                });
                return;
            default:
                q94Var.c = false;
                return;
        }
    }
}
