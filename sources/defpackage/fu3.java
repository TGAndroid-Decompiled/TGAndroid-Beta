package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Iterator;
public final class fu3 implements Handler.Callback {
    public final byte a;
    public final Object b;

    public fu3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ju3) obj).handleMessage(message);
                return true;
            case 1:
                bk6 bk6Var = (bk6) obj;
                zj6 zj6Var = bk6Var.d;
                zj6Var.getClass();
                Iterator it = bk6Var.e.iterator();
                while (it.hasNext()) {
                    ak6 ak6Var = (ak6) it.next();
                    if (!ak6Var.d && ak6Var.c) {
                        bs4 f = ak6Var.b.f();
                        ak6Var.b = new n51();
                        ak6Var.c = false;
                        zj6Var.d(ak6Var.a, f);
                    }
                    fzb fzbVar = bk6Var.c;
                    fzbVar.getClass();
                    if (fzbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            case 2:
                kb0 kb0Var = (kb0) obj;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return false;
                            }
                            ((wvb) kb0Var.j).a();
                        } else {
                            ((vvb) kb0Var.i).a();
                        }
                    } else {
                        ((uvb) kb0Var.h).a();
                    }
                } else {
                    ((tvb) kb0Var.g).a();
                }
                return true;
            default:
                ylc ylcVar = (ylc) obj;
                if (!ylcVar.B || message.what == 4) {
                    try {
                        int i2 = message.what;
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 != 3) {
                                    if (i2 != 4) {
                                        return false;
                                    }
                                    ylcVar.b(message.arg1, (td4) message.obj);
                                } else {
                                    ylcVar.a();
                                }
                            } else {
                                ylcVar.m.add((j9a) message.obj);
                                if (!ylcVar.v) {
                                    ylcVar.i.j(3);
                                    ylcVar.v = true;
                                }
                            }
                        } else {
                            ArrayList arrayList = ylcVar.j;
                            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                ((fpa) arrayList.get(i3)).start();
                            }
                        }
                    } catch (RuntimeException e) {
                        ylcVar.b(2, td4.d(e));
                    } catch (td4 e2) {
                        ylcVar.b(2, e2);
                    }
                }
                return true;
        }
    }
}
