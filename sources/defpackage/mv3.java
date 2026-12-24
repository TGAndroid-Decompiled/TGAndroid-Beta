package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Iterator;
public final class mv3 implements Handler.Callback {
    public final byte a;
    public final Object b;

    public mv3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qv3) obj).handleMessage(message);
                return true;
            case 1:
                kl6 kl6Var = (kl6) obj;
                il6 il6Var = kl6Var.d;
                il6Var.getClass();
                Iterator it = kl6Var.e.iterator();
                while (it.hasNext()) {
                    jl6 jl6Var = (jl6) it.next();
                    if (!jl6Var.d && jl6Var.c) {
                        ht4 f = jl6Var.b.f();
                        jl6Var.b = new n61();
                        jl6Var.c = false;
                        il6Var.d(jl6Var.a, f);
                    }
                    h1c h1cVar = kl6Var.c;
                    h1cVar.getClass();
                    if (h1cVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            case 2:
                kc0 kc0Var = (kc0) obj;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return false;
                            }
                            ((xxb) kc0Var.j).a();
                        } else {
                            ((wxb) kc0Var.i).a();
                        }
                    } else {
                        ((vxb) kc0Var.h).a();
                    }
                } else {
                    ((uxb) kc0Var.g).a();
                }
                return true;
            default:
                coc cocVar = (coc) obj;
                if (!cocVar.B || message.what == 4) {
                    try {
                        int i2 = message.what;
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 != 3) {
                                    if (i2 != 4) {
                                        return false;
                                    }
                                    cocVar.b(message.arg1, (xe4) message.obj);
                                } else {
                                    cocVar.a();
                                }
                            } else {
                                cocVar.m.add((xaa) message.obj);
                                if (!cocVar.v) {
                                    cocVar.i.j(3);
                                    cocVar.v = true;
                                }
                            }
                        } else {
                            ArrayList arrayList = cocVar.j;
                            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                ((wqa) arrayList.get(i3)).start();
                            }
                        }
                    } catch (RuntimeException e) {
                        cocVar.b(2, xe4.d(e));
                    } catch (xe4 e2) {
                        cocVar.b(2, e2);
                    }
                }
                return true;
        }
    }
}
