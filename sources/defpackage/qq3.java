package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Iterator;
public final class qq3 implements Handler.Callback {
    public final byte a;
    public final Object b;

    public qq3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((uq3) obj).handleMessage(message);
                return true;
            case 1:
                pb6 pb6Var = (pb6) obj;
                nb6 nb6Var = pb6Var.d;
                nb6Var.getClass();
                Iterator it = pb6Var.e.iterator();
                while (it.hasNext()) {
                    ob6 ob6Var = (ob6) it.next();
                    if (!ob6Var.d && ob6Var.c) {
                        rm4 g = ob6Var.b.g();
                        ob6Var.b = new t41();
                        ob6Var.c = false;
                        nb6Var.h(ob6Var.a, g);
                    }
                    zjb zjbVar = pb6Var.c;
                    zjbVar.getClass();
                    if (zjbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            case 2:
                nb0 nb0Var = (nb0) obj;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return false;
                            }
                            ((sgb) nb0Var.j).a();
                        } else {
                            ((rgb) nb0Var.i).a();
                        }
                    } else {
                        ((oc) nb0Var.h).j();
                    }
                } else {
                    ((qgb) nb0Var.g).a();
                }
                return true;
            default:
                v9f v9fVar = (v9f) obj;
                if (!v9fVar.B || message.what == 4) {
                    try {
                        int i2 = message.what;
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 != 3) {
                                    if (i2 != 4) {
                                        return false;
                                    }
                                    v9fVar.b(message.arg1, (b94) message.obj);
                                } else {
                                    v9fVar.a();
                                }
                            } else {
                                v9fVar.m.add((vw9) message.obj);
                                if (!v9fVar.v) {
                                    v9fVar.i.j(3);
                                    v9fVar.v = true;
                                }
                            }
                        } else {
                            ArrayList arrayList = v9fVar.j;
                            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                ((yba) arrayList.get(i3)).start();
                            }
                        }
                    } catch (b94 e) {
                        v9fVar.b(2, e);
                    } catch (RuntimeException e2) {
                        v9fVar.b(2, b94.d(e2));
                    }
                }
                return true;
        }
    }
}
