package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class v92 implements RequestDelegate {
    public final byte a;
    public final ga2 b;

    public v92(ga2 ga2Var, byte b) {
        this.a = b;
        this.b = ga2Var;
    }

    @Override
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final ga2 ga2Var = this.b;
        switch (b) {
            case 0:
                if (loa.d(flb.boolTrue, tLObject)) {
                    pm.h3(new w92(ga2Var, (byte) 3));
                    return;
                }
                return;
            case 1:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        ga2 ga2Var2 = ga2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = ga2Var2.j0;
                                ga2Var2.h0 = false;
                                if (tLObject2 != null && ga2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        ga2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    wld wldVar = (wld) tLObject2;
                                    for (int i2 = 0; i2 < wldVar.chats.size(); i2++) {
                                        nb nbVar = new nb(ga2Var2.getParentActivity(), new z92(ga2Var2, (byte) 0), false, 0);
                                        iqb iqbVar = wldVar.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != wldVar.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(z, iqbVar);
                                        arrayList.add(nbVar);
                                        ga2Var2.y.addView(nbVar, g2i.o(-1, 72));
                                    }
                                    ga2Var2.p0();
                                    return;
                                }
                                return;
                            default:
                                if (loa.d(flb.boolTrue, tLObject2)) {
                                    for (int i3 = 0; i3 < ga2Var2.b0.usernames.size(); i3++) {
                                        sad sadVar = ga2Var2.b0.usernames.get(i3);
                                        if (sadVar != null && sadVar.active && !sadVar.editable) {
                                            sadVar.active = false;
                                        }
                                    }
                                }
                                ga2Var2.x0 = false;
                                pm.h3(new w92(ga2Var2, (byte) 4));
                                return;
                        }
                    }
                });
                return;
            case 2:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        ga2 ga2Var2 = ga2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = ga2Var2.j0;
                                ga2Var2.h0 = false;
                                if (tLObject2 != null && ga2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        ga2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    wld wldVar = (wld) tLObject2;
                                    for (int i2 = 0; i2 < wldVar.chats.size(); i2++) {
                                        nb nbVar = new nb(ga2Var2.getParentActivity(), new z92(ga2Var2, (byte) 0), false, 0);
                                        iqb iqbVar = wldVar.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != wldVar.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(z, iqbVar);
                                        arrayList.add(nbVar);
                                        ga2Var2.y.addView(nbVar, g2i.o(-1, 72));
                                    }
                                    ga2Var2.p0();
                                    return;
                                }
                                return;
                            default:
                                if (loa.d(flb.boolTrue, tLObject2)) {
                                    for (int i3 = 0; i3 < ga2Var2.b0.usernames.size(); i3++) {
                                        sad sadVar = ga2Var2.b0.usernames.get(i3);
                                        if (sadVar != null && sadVar.active && !sadVar.editable) {
                                            sadVar.active = false;
                                        }
                                    }
                                }
                                ga2Var2.x0 = false;
                                pm.h3(new w92(ga2Var2, (byte) 4));
                                return;
                        }
                    }
                });
                return;
            default:
                pm.h3(new ay1(ga2Var, jxbVar, (byte) 26));
                return;
        }
    }
}
