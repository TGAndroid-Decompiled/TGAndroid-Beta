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
public final class ujb implements zc8 {
    public final odb a;
    public final ArrayList b;
    public final Context c;
    public final dkb d;

    public ujb(dkb dkbVar, odb odbVar, ArrayList arrayList, Context context) {
        this.d = dkbVar;
        this.a = odbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        dkb dkbVar = this.d;
        if (dkbVar.K == i && dkbVar.J == j) {
            return;
        }
        dkbVar.J = j;
        dkbVar.K = i;
    }

    public final void b(boolean z) {
        int i;
        dkb dkbVar = this.d;
        e eVar = dkbVar.f;
        if (dkbVar.b) {
            if (!dkbVar.c) {
                if (z) {
                    ul.W2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                } else {
                    ul.X2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                }
            }
            return;
        }
        WindowManager.LayoutParams layoutParams = dkbVar.r;
        if (z) {
            i = 48;
        } else {
            i = 16;
        }
        layoutParams.softInputMode = i;
        try {
            dkbVar.n.updateViewLayout(dkbVar.s, layoutParams);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, f40 f40Var) {
        String uri2;
        String uri3;
        long j2;
        ckb ckbVar;
        dkb dkbVar = this.d;
        ArrayList arrayList = dkbVar.M0;
        if (!dkbVar.H0 && dkbVar.V >= 0.9f) {
            Uri uri4 = dkbVar.F0;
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
            if (equals && (ckbVar = dkbVar.A0) != null) {
                if (equals) {
                    dkbVar.G0 = f40Var;
                    f40Var.c = ckbVar;
                    f40Var.b = null;
                    ckbVar.setSpeed(dkb.B1);
                    f40 f40Var2 = dkbVar.G0;
                    f40Var2.a = dkbVar.A0.firstFrameRendered;
                    f40Var2.e = dkbVar.z0;
                    f40Var2.f = dkbVar.C0;
                    f40Var2.d = dkbVar.D0;
                    if4.b("StoryViewer requestPlayer: same url");
                }
            } else {
                dkbVar.F0 = uri;
                oe6 oe6Var = dkbVar.E0;
                if (oe6Var != null) {
                    oe6Var.e(0L, null);
                }
                ne6 ne6Var = dkbVar.B0;
                if (ne6Var != null) {
                    if (ne6Var.n) {
                        ne6Var.d();
                    } else {
                        ne6Var.h();
                    }
                    dkbVar.B0 = null;
                }
                ckb ckbVar2 = dkbVar.A0;
                if (ckbVar2 != null) {
                    ckbVar2.release(null);
                    dkbVar.A0 = null;
                }
                f40 f40Var3 = dkbVar.G0;
                if (f40Var3 != null) {
                    f40Var3.c = null;
                    f40Var3.b = null;
                    f40Var3.a = false;
                    f40Var3.e = null;
                    f40Var3.f = null;
                    f40Var3.d = null;
                    f40Var3.m();
                    dkbVar.G0 = null;
                }
                if (uri != null) {
                    dkbVar.G0 = f40Var;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        } else if (((ckb) arrayList.get(i)).uri.equals(uri)) {
                            dkbVar.A0 = (ckb) arrayList.remove(i);
                            break;
                        } else {
                            i++;
                        }
                    }
                    ckb ckbVar3 = dkbVar.A0;
                    if (ckbVar3 == null) {
                        ckbVar3 = new ckb(dkbVar, dkbVar.D0, dkbVar.C0);
                        dkbVar.A0 = ckbVar3;
                        ckbVar3.document = document;
                    }
                    ckbVar3.uri = uri;
                    ckbVar3.setSpeed(dkb.B1);
                    f40 f40Var4 = dkbVar.G0;
                    ckb ckbVar4 = dkbVar.A0;
                    f40Var4.c = ckbVar4;
                    f40Var4.a = false;
                    f40Var4.e = dkbVar.z0;
                    f40Var4.f = dkbVar.C0;
                    f40Var4.d = dkbVar.D0;
                    f40Var4.b = null;
                    TLRPC.Document document2 = ckbVar4.document;
                    if (document2 != null) {
                        og4.J.put(Long.valueOf(document2.id), 3);
                    } else {
                        ConcurrentHashMap concurrentHashMap = og4.I;
                    }
                    df4.H(dkbVar.h).i(3, dkbVar.A0.document, null, null, null, null);
                    if (j == 0) {
                        long j3 = dkbVar.t1;
                        if (j3 != 0) {
                            dkbVar.G0.a = true;
                            j2 = j3;
                            if4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                            ((ckb) dkbVar.G0.c).start(false, dkbVar.A(), uri, j2, dkb.D1, dkb.B1);
                            dkbVar.G0.m();
                        }
                    }
                    j2 = j;
                    if4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                    ((ckb) dkbVar.G0.c).start(false, dkbVar.A(), uri, j2, dkb.D1, dkb.B1);
                    dkbVar.G0.m();
                } else {
                    if4.b("StoryViewer requestPlayer: url is null (1)");
                }
            }
            if (uri == null) {
                z = false;
            }
            i(false, z);
            dkbVar.t1 = 0L;
            dkbVar.U();
            return;
        }
        oe6 oe6Var2 = dkbVar.E0;
        if (oe6Var2 != null) {
            oe6Var2.e(0L, null);
        }
        ne6 ne6Var2 = dkbVar.B0;
        if (ne6Var2 != null) {
            if (ne6Var2.n) {
                ne6Var2.d();
            } else {
                ne6Var2.h();
            }
            dkbVar.B0 = null;
        }
        if4.b("StoryViewer requestPlayer ignored, because closed: " + dkbVar.H0 + ", " + dkbVar.V);
        f40Var.a = false;
        f40Var.c = null;
        f40Var.b = null;
    }

    public final void d(float f) {
        dkb dkbVar = this.d;
        if (dkbVar.s0 != f) {
            dkbVar.s0 = f;
            dkbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        ckb ckbVar;
        dkb dkbVar = this.d;
        if (!dkbVar.f1 && z && dkbVar.l0) {
            dkbVar.l0 = false;
            f40 f40Var = dkbVar.G0;
            if (f40Var != null && (ckbVar = (ckb) f40Var.c) != null) {
                ckbVar.setSeeking(false);
            }
            dd8 w = dkbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        dkbVar.f1 = z;
        dkbVar.U();
    }

    public final void g(boolean z) {
        dkb dkbVar = this.d;
        dkbVar.X0 = z;
        dkbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.u(dialog);
    }

    public final void i(boolean z, boolean z2) {
        int i;
        int i2;
        dkb dkbVar = this.d;
        oe6 oe6Var = dkbVar.E0;
        int i3 = 8;
        if (oe6Var != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            oe6Var.setVisibility(i2);
        }
        SurfaceView surfaceView = dkbVar.D0;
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
        vjb vjbVar = dkbVar.C0;
        if (vjbVar != null) {
            if (!z) {
                i3 = 0;
            }
            vjbVar.setVisibility(i3);
        }
    }

    public final void j() {
        int indexOf;
        dkb dkbVar = this.d;
        odb odbVar = this.a;
        if (odbVar != null) {
            if (dkbVar.o0.y0 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(dkbVar.o0.y0);
            if (dkbVar.o0.getCurrentPeerView() == null) {
                indexOf = -1;
            } else {
                indexOf = arrayList.indexOf(dkbVar.o0.getCurrentPeerView().getCurrentDay());
            }
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
                if (!dkbVar.o0.E(true)) {
                    dkbVar.o(false);
                    return;
                }
                dkbVar.o0.H0 = new vza(this, odbVar, arrayList, (byte) 25);
                return;
            }
            dkbVar.o(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.b);
        int indexOf2 = arrayList2.indexOf(Long.valueOf(dkbVar.o0.getCurrentPeerView().getCurrentPeer()));
        if (indexOf2 >= 0) {
            arrayList2.remove(indexOf2);
            if (!dkbVar.o0.E(true)) {
                dkbVar.o(false);
                return;
            }
            dkbVar.o0.H0 = new j69(this, arrayList2, indexOf2, (byte) 22);
            return;
        }
        dkbVar.o(false);
    }
}
