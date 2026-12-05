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
public final class ljb implements sc8 {
    public final fdb a;
    public final ArrayList b;
    public final Context c;
    public final ujb d;

    public ljb(ujb ujbVar, fdb fdbVar, ArrayList arrayList, Context context) {
        this.d = ujbVar;
        this.a = fdbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        ujb ujbVar = this.d;
        if (ujbVar.K == i && ujbVar.J == j) {
            return;
        }
        ujbVar.J = j;
        ujbVar.K = i;
    }

    public final void b(boolean z) {
        int i;
        ujb ujbVar = this.d;
        e eVar = ujbVar.f;
        if (ujbVar.b) {
            if (!ujbVar.c) {
                if (z) {
                    pl.W2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                } else {
                    pl.X2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                }
            }
            return;
        }
        WindowManager.LayoutParams layoutParams = ujbVar.r;
        if (z) {
            i = 48;
        } else {
            i = 16;
        }
        layoutParams.softInputMode = i;
        try {
            ujbVar.n.updateViewLayout(ujbVar.s, layoutParams);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, a40 a40Var) {
        String uri2;
        String uri3;
        long j2;
        tjb tjbVar;
        ujb ujbVar = this.d;
        ArrayList arrayList = ujbVar.M0;
        if (!ujbVar.H0 && ujbVar.V >= 0.9f) {
            Uri uri4 = ujbVar.F0;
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
            if (equals && (tjbVar = ujbVar.A0) != null) {
                if (equals) {
                    ujbVar.G0 = a40Var;
                    a40Var.c = tjbVar;
                    a40Var.b = null;
                    tjbVar.setSpeed(ujb.B1);
                    a40 a40Var2 = ujbVar.G0;
                    a40Var2.a = ujbVar.A0.firstFrameRendered;
                    a40Var2.e = ujbVar.z0;
                    a40Var2.f = ujbVar.C0;
                    a40Var2.d = ujbVar.D0;
                    ef4.b("StoryViewer requestPlayer: same url");
                }
            } else {
                ujbVar.F0 = uri;
                je6 je6Var = ujbVar.E0;
                if (je6Var != null) {
                    je6Var.e(0L, null);
                }
                ie6 ie6Var = ujbVar.B0;
                if (ie6Var != null) {
                    if (ie6Var.n) {
                        ie6Var.d();
                    } else {
                        ie6Var.h();
                    }
                    ujbVar.B0 = null;
                }
                tjb tjbVar2 = ujbVar.A0;
                if (tjbVar2 != null) {
                    tjbVar2.release(null);
                    ujbVar.A0 = null;
                }
                a40 a40Var3 = ujbVar.G0;
                if (a40Var3 != null) {
                    a40Var3.c = null;
                    a40Var3.b = null;
                    a40Var3.a = false;
                    a40Var3.e = null;
                    a40Var3.f = null;
                    a40Var3.d = null;
                    a40Var3.m();
                    ujbVar.G0 = null;
                }
                if (uri != null) {
                    ujbVar.G0 = a40Var;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        } else if (((tjb) arrayList.get(i)).uri.equals(uri)) {
                            ujbVar.A0 = (tjb) arrayList.remove(i);
                            break;
                        } else {
                            i++;
                        }
                    }
                    tjb tjbVar3 = ujbVar.A0;
                    if (tjbVar3 == null) {
                        tjbVar3 = new tjb(ujbVar, ujbVar.D0, ujbVar.C0);
                        ujbVar.A0 = tjbVar3;
                        tjbVar3.document = document;
                    }
                    tjbVar3.uri = uri;
                    tjbVar3.setSpeed(ujb.B1);
                    a40 a40Var4 = ujbVar.G0;
                    tjb tjbVar4 = ujbVar.A0;
                    a40Var4.c = tjbVar4;
                    a40Var4.a = false;
                    a40Var4.e = ujbVar.z0;
                    a40Var4.f = ujbVar.C0;
                    a40Var4.d = ujbVar.D0;
                    a40Var4.b = null;
                    TLRPC.Document document2 = tjbVar4.document;
                    if (document2 != null) {
                        kg4.J.put(Long.valueOf(document2.id), 3);
                    } else {
                        ConcurrentHashMap concurrentHashMap = kg4.I;
                    }
                    ze4.H(ujbVar.h).i(3, ujbVar.A0.document, null, null, null, null);
                    if (j == 0) {
                        long j3 = ujbVar.t1;
                        if (j3 != 0) {
                            ujbVar.G0.a = true;
                            j2 = j3;
                            ef4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                            ((tjb) ujbVar.G0.c).start(false, ujbVar.A(), uri, j2, ujb.D1, ujb.B1);
                            ujbVar.G0.m();
                        }
                    }
                    j2 = j;
                    ef4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                    ((tjb) ujbVar.G0.c).start(false, ujbVar.A(), uri, j2, ujb.D1, ujb.B1);
                    ujbVar.G0.m();
                } else {
                    ef4.b("StoryViewer requestPlayer: url is null (1)");
                }
            }
            if (uri == null) {
                z = false;
            }
            i(false, z);
            ujbVar.t1 = 0L;
            ujbVar.U();
            return;
        }
        je6 je6Var2 = ujbVar.E0;
        if (je6Var2 != null) {
            je6Var2.e(0L, null);
        }
        ie6 ie6Var2 = ujbVar.B0;
        if (ie6Var2 != null) {
            if (ie6Var2.n) {
                ie6Var2.d();
            } else {
                ie6Var2.h();
            }
            ujbVar.B0 = null;
        }
        ef4.b("StoryViewer requestPlayer ignored, because closed: " + ujbVar.H0 + ", " + ujbVar.V);
        a40Var.a = false;
        a40Var.c = null;
        a40Var.b = null;
    }

    public final void d(float f) {
        ujb ujbVar = this.d;
        if (ujbVar.s0 != f) {
            ujbVar.s0 = f;
            ujbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        tjb tjbVar;
        ujb ujbVar = this.d;
        if (!ujbVar.f1 && z && ujbVar.l0) {
            ujbVar.l0 = false;
            a40 a40Var = ujbVar.G0;
            if (a40Var != null && (tjbVar = (tjb) a40Var.c) != null) {
                tjbVar.setSeeking(false);
            }
            wc8 x = ujbVar.x();
            if (x != null) {
                x.invalidate();
            }
        }
        ujbVar.f1 = z;
        ujbVar.U();
    }

    public final void g(boolean z) {
        ujb ujbVar = this.d;
        ujbVar.X0 = z;
        ujbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        int i;
        int i2;
        ujb ujbVar = this.d;
        je6 je6Var = ujbVar.E0;
        int i3 = 8;
        if (je6Var != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            je6Var.setVisibility(i2);
        }
        SurfaceView surfaceView = ujbVar.D0;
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
        mjb mjbVar = ujbVar.C0;
        if (mjbVar != null) {
            if (!z) {
                i3 = 0;
            }
            mjbVar.setVisibility(i3);
        }
    }

    public final void j() {
        int indexOf;
        ujb ujbVar = this.d;
        fdb fdbVar = this.a;
        if (fdbVar != null) {
            if (ujbVar.o0.y0 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(ujbVar.o0.y0);
            if (ujbVar.o0.getCurrentPeerView() == null) {
                indexOf = -1;
            } else {
                indexOf = arrayList.indexOf(ujbVar.o0.getCurrentPeerView().getCurrentDay());
            }
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
                if (!ujbVar.o0.E(true)) {
                    ujbVar.o(false);
                    return;
                }
                ujbVar.o0.H0 = new mza(this, fdbVar, arrayList, (byte) 25);
                return;
            }
            ujbVar.o(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.b);
        int indexOf2 = arrayList2.indexOf(Long.valueOf(ujbVar.o0.getCurrentPeerView().getCurrentPeer()));
        if (indexOf2 >= 0) {
            arrayList2.remove(indexOf2);
            if (!ujbVar.o0.E(true)) {
                ujbVar.o(false);
                return;
            }
            ujbVar.o0.H0 = new a69(this, arrayList2, indexOf2, (byte) 22);
            return;
        }
        ujbVar.o(false);
    }
}
