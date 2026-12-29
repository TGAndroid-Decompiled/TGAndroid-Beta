package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Iterator;
public final class gs3 implements Handler.Callback {
    public final byte a;
    public final Object b;

    public gs3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ks3) obj).handleMessage(message);
                return true;
            case 1:
                df6 df6Var = (df6) obj;
                bf6 bf6Var = df6Var.d;
                bf6Var.getClass();
                Iterator it = df6Var.e.iterator();
                while (it.hasNext()) {
                    cf6 cf6Var = (cf6) it.next();
                    if (!cf6Var.d && cf6Var.c) {
                        dp4 h = cf6Var.b.h();
                        cf6Var.b = new f51();
                        cf6Var.c = false;
                        bf6Var.h(cf6Var.a, h);
                    }
                    krb krbVar = df6Var.c;
                    krbVar.getClass();
                    if (krbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            case 2:
                sb0 sb0Var = (sb0) obj;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return false;
                            }
                            ((cob) sb0Var.j).a();
                        } else {
                            ((bob) sb0Var.i).a();
                        }
                    } else {
                        ((aob) sb0Var.h).a();
                    }
                } else {
                    ((znb) sb0Var.g).a();
                }
                return true;
            default:
                l1f l1fVar = (l1f) obj;
                if (!l1fVar.B || message.what == 4) {
                    try {
                        int i2 = message.what;
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 != 3) {
                                    if (i2 != 4) {
                                        return false;
                                    }
                                    l1fVar.b(message.arg1, (cb4) message.obj);
                                } else {
                                    l1fVar.a();
                                }
                            } else {
                                l1fVar.m.add((t2a) message.obj);
                                if (!l1fVar.v) {
                                    l1fVar.i.j(3);
                                    l1fVar.v = true;
                                }
                            }
                        } else {
                            ArrayList arrayList = l1fVar.j;
                            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                ((fia) arrayList.get(i3)).start();
                            }
                        }
                    } catch (cb4 e) {
                        l1fVar.b(2, e);
                    } catch (RuntimeException e2) {
                        l1fVar.b(2, cb4.d(e2));
                    }
                }
                return true;
        }
    }
}
