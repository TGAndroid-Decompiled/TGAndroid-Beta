package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.WindowManager;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lkb implements vd8 {
    public final feb a;
    public final ArrayList b;
    public final Context c;
    public final ukb d;

    public lkb(ukb ukbVar, feb febVar, ArrayList arrayList, Context context) {
        this.d = ukbVar;
        this.a = febVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        ukb ukbVar = this.d;
        if (ukbVar.K == i && ukbVar.J == j) {
            return;
        }
        ukbVar.J = j;
        ukbVar.K = i;
    }

    public final void b(boolean z) {
        int i;
        ukb ukbVar = this.d;
        e eVar = ukbVar.f;
        if (ukbVar.b) {
            if (!ukbVar.c) {
                if (z) {
                    am.X2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                } else {
                    am.Y2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                }
            }
            return;
        }
        WindowManager.LayoutParams layoutParams = ukbVar.r;
        if (z) {
            i = 48;
        } else {
            i = 16;
        }
        layoutParams.softInputMode = i;
        try {
            ukbVar.n.updateViewLayout(ukbVar.s, layoutParams);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, k40 k40Var) {
        String uri2;
        String uri3;
        long j2;
        tkb tkbVar;
        ukb ukbVar = this.d;
        ArrayList arrayList = ukbVar.M0;
        if (!ukbVar.H0 && ukbVar.V >= 0.9f) {
            Uri uri4 = ukbVar.F0;
            if (uri4 == null) {
                uri2 = null;
            } else {
                uri2 = uri4.toString();
            }
            if (uri == null) {
                uri3 = null;
            } else {
                uri3 = uri.toString();
            }
            boolean equals = TextUtils.equals(uri2, uri3);
            boolean z = true;
            if (equals && (tkbVar = ukbVar.A0) != null) {
                if (equals) {
                    ukbVar.G0 = k40Var;
                    k40Var.c = tkbVar;
                    k40Var.b = null;
                    tkbVar.setSpeed(ukb.B1);
                    k40 k40Var2 = ukbVar.G0;
                    k40Var2.a = ukbVar.A0.firstFrameRendered;
                    k40Var2.e = ukbVar.z0;
                    k40Var2.f = ukbVar.C0;
                    k40Var2.d = ukbVar.D0;
                    lf4.b("StoryViewer requestPlayer: same url");
                }
            } else {
                ukbVar.F0 = uri;
                sf6 sf6Var = ukbVar.E0;
                if (sf6Var != null) {
                    sf6Var.e(0L, null);
                }
                rf6 rf6Var = ukbVar.B0;
                if (rf6Var != null) {
                    if (rf6Var.n) {
                        rf6Var.d();
                    } else {
                        rf6Var.h();
                    }
                    ukbVar.B0 = null;
                }
                tkb tkbVar2 = ukbVar.A0;
                if (tkbVar2 != null) {
                    tkbVar2.release(null);
                    ukbVar.A0 = null;
                }
                k40 k40Var3 = ukbVar.G0;
                if (k40Var3 != null) {
                    k40Var3.c = null;
                    k40Var3.b = null;
                    k40Var3.a = false;
                    k40Var3.e = null;
                    k40Var3.f = null;
                    k40Var3.d = null;
                    k40Var3.m();
                    ukbVar.G0 = null;
                }
                if (uri != null) {
                    ukbVar.G0 = k40Var;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        } else if (((tkb) arrayList.get(i)).uri.equals(uri)) {
                            ukbVar.A0 = (tkb) arrayList.remove(i);
                            break;
                        } else {
                            i++;
                        }
                    }
                    tkb tkbVar3 = ukbVar.A0;
                    if (tkbVar3 == null) {
                        tkbVar3 = new tkb(ukbVar, ukbVar.D0, ukbVar.C0);
                        ukbVar.A0 = tkbVar3;
                        tkbVar3.document = document;
                    }
                    tkbVar3.uri = uri;
                    tkbVar3.setSpeed(ukb.B1);
                    k40 k40Var4 = ukbVar.G0;
                    tkb tkbVar4 = ukbVar.A0;
                    k40Var4.c = tkbVar4;
                    k40Var4.a = false;
                    k40Var4.e = ukbVar.z0;
                    k40Var4.f = ukbVar.C0;
                    k40Var4.d = ukbVar.D0;
                    k40Var4.b = null;
                    TLRPC.Document document2 = tkbVar4.document;
                    if (document2 != null) {
                        rg4.J.put(Long.valueOf(document2.id), 3);
                    } else {
                        ConcurrentHashMap concurrentHashMap = rg4.I;
                    }
                    gf4.H(ukbVar.h).i(3, ukbVar.A0.document, null, null, null, null);
                    if (j == 0) {
                        long j3 = ukbVar.t1;
                        if (j3 != 0) {
                            ukbVar.G0.a = true;
                            j2 = j3;
                            lf4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                            ((tkb) ukbVar.G0.c).start(false, ukbVar.A(), uri, j2, ukb.D1, ukb.B1);
                            ukbVar.G0.m();
                        }
                    }
                    j2 = j;
                    lf4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                    ((tkb) ukbVar.G0.c).start(false, ukbVar.A(), uri, j2, ukb.D1, ukb.B1);
                    ukbVar.G0.m();
                } else {
                    lf4.b("StoryViewer requestPlayer: url is null (1)");
                }
            }
            if (uri == null) {
                z = false;
            }
            i(false, z);
            ukbVar.t1 = 0L;
            ukbVar.U();
            return;
        }
        sf6 sf6Var2 = ukbVar.E0;
        if (sf6Var2 != null) {
            sf6Var2.e(0L, null);
        }
        rf6 rf6Var2 = ukbVar.B0;
        if (rf6Var2 != null) {
            if (rf6Var2.n) {
                rf6Var2.d();
            } else {
                rf6Var2.h();
            }
            ukbVar.B0 = null;
        }
        lf4.b("StoryViewer requestPlayer ignored, because closed: " + ukbVar.H0 + ", " + ukbVar.V);
        k40Var.a = false;
        k40Var.c = null;
        k40Var.b = null;
    }

    public final void d(float f) {
        ukb ukbVar = this.d;
        if (ukbVar.s0 != f) {
            ukbVar.s0 = f;
            ukbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        tkb tkbVar;
        ukb ukbVar = this.d;
        if (!ukbVar.f1 && z && ukbVar.l0) {
            ukbVar.l0 = false;
            k40 k40Var = ukbVar.G0;
            if (k40Var != null && (tkbVar = (tkb) k40Var.c) != null) {
                tkbVar.setSeeking(false);
            }
            zd8 w = ukbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        ukbVar.f1 = z;
        ukbVar.U();
    }

    public final void g(boolean z) {
        ukb ukbVar = this.d;
        ukbVar.X0 = z;
        ukbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.u(dialog);
    }

    public final void i(boolean z, boolean z2) {
        int i;
        int i2;
        ukb ukbVar = this.d;
        sf6 sf6Var = ukbVar.E0;
        int i3 = 8;
        if (sf6Var != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            sf6Var.setVisibility(i2);
        }
        SurfaceView surfaceView = ukbVar.D0;
        if (surfaceView != null) {
            if (z) {
                i = 8;
            } else if (z2) {
                i = 0;
            } else {
                i = 4;
            }
            surfaceView.setVisibility(i);
        }
        mkb mkbVar = ukbVar.C0;
        if (mkbVar != null) {
            if (!z) {
                i3 = 0;
            }
            mkbVar.setVisibility(i3);
        }
    }

    public final void j() {
        int indexOf;
        ukb ukbVar = this.d;
        feb febVar = this.a;
        if (febVar != null) {
            if (ukbVar.o0.y0 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(ukbVar.o0.y0);
            if (ukbVar.o0.getCurrentPeerView() == null) {
                indexOf = -1;
            } else {
                indexOf = arrayList.indexOf(ukbVar.o0.getCurrentPeerView().getCurrentDay());
            }
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
                if (!ukbVar.o0.E(true)) {
                    ukbVar.o(false);
                    return;
                }
                ukbVar.o0.H0 = new j0b(this, febVar, arrayList, (byte) 26);
                return;
            }
            ukbVar.o(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.b);
        int indexOf2 = arrayList2.indexOf(Long.valueOf(ukbVar.o0.getCurrentPeerView().getCurrentPeer()));
        if (indexOf2 >= 0) {
            arrayList2.remove(indexOf2);
            if (!ukbVar.o0.E(true)) {
                ukbVar.o(false);
                return;
            }
            ukbVar.o0.H0 = new hz8(this, arrayList2, indexOf2, (byte) 24);
            return;
        }
        ukbVar.o(false);
    }
}
