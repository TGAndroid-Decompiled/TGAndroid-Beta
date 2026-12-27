package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Iterator;
public final class gv3 implements Handler.Callback {
    public final byte a;
    public final Object b;

    public gv3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((kv3) obj).handleMessage(message);
                return true;
            case 1:
                el6 el6Var = (el6) obj;
                cl6 cl6Var = el6Var.d;
                cl6Var.getClass();
                Iterator it = el6Var.e.iterator();
                while (it.hasNext()) {
                    dl6 dl6Var = (dl6) it.next();
                    if (!dl6Var.d && dl6Var.c) {
                        at4 f = dl6Var.b.f();
                        dl6Var.b = new h61();
                        dl6Var.c = false;
                        cl6Var.g(dl6Var.a, f);
                    }
                    a1c a1cVar = el6Var.c;
                    a1cVar.getClass();
                    if (a1cVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            case 2:
                ic0 ic0Var = (ic0) obj;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return false;
                            }
                            ((qxb) ic0Var.j).a();
                        } else {
                            ((pxb) ic0Var.i).a();
                        }
                    } else {
                        ((oxb) ic0Var.h).a();
                    }
                } else {
                    ((nxb) ic0Var.g).a();
                }
                return true;
            default:
                g7e g7eVar = (g7e) obj;
                if (!g7eVar.B || message.what == 4) {
                    try {
                        int i2 = message.what;
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 != 3) {
                                    if (i2 != 4) {
                                        return false;
                                    }
                                    g7eVar.b(message.arg1, (qe4) message.obj);
                                } else {
                                    g7eVar.a();
                                }
                            } else {
                                g7eVar.m.add((paa) message.obj);
                                if (!g7eVar.v) {
                                    g7eVar.i.j(3);
                                    g7eVar.v = true;
                                }
                            }
                        } else {
                            ArrayList arrayList = g7eVar.j;
                            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                ((oqa) arrayList.get(i3)).start();
                            }
                        }
                    } catch (RuntimeException e) {
                        g7eVar.b(2, qe4.d(e));
                    } catch (qe4 e2) {
                        g7eVar.b(2, e2);
                    }
                }
                return true;
        }
    }
}
