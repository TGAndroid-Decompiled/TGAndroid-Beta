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
public final class cfb implements s88 {
    public final s8b a;
    public final ArrayList b;
    public final Context c;
    public final lfb d;

    public cfb(lfb lfbVar, s8b s8bVar, ArrayList arrayList, Context context) {
        this.d = lfbVar;
        this.a = s8bVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        lfb lfbVar = this.d;
        if (lfbVar.K == i && lfbVar.J == j) {
            return;
        }
        lfbVar.J = j;
        lfbVar.K = i;
    }

    public final void b(boolean z) {
        int i;
        lfb lfbVar = this.d;
        e eVar = lfbVar.f;
        if (lfbVar.b) {
            if (!lfbVar.c) {
                if (z) {
                    hm.U2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                } else {
                    hm.V2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                }
            }
            return;
        }
        WindowManager.LayoutParams layoutParams = lfbVar.r;
        if (z) {
            i = 48;
        } else {
            i = 16;
        }
        layoutParams.softInputMode = i;
        try {
            lfbVar.n.updateViewLayout(lfbVar.s, layoutParams);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, c40 c40Var) {
        String uri2;
        String uri3;
        long j2;
        kfb kfbVar;
        lfb lfbVar = this.d;
        ArrayList arrayList = lfbVar.M0;
        if (!lfbVar.H0 && lfbVar.V >= 0.9f) {
            Uri uri4 = lfbVar.F0;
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
            if (equals && (kfbVar = lfbVar.A0) != null) {
                if (equals) {
                    lfbVar.G0 = c40Var;
                    c40Var.c = kfbVar;
                    c40Var.b = null;
                    kfbVar.setSpeed(lfb.B1);
                    c40 c40Var2 = lfbVar.G0;
                    c40Var2.a = lfbVar.A0.firstFrameRendered;
                    c40Var2.e = lfbVar.z0;
                    c40Var2.f = lfbVar.C0;
                    c40Var2.d = lfbVar.D0;
                    fd4.b("StoryViewer requestPlayer: same url");
                }
            } else {
                lfbVar.F0 = uri;
                xb6 xb6Var = lfbVar.E0;
                if (xb6Var != null) {
                    xb6Var.e(0L, null);
                }
                wb6 wb6Var = lfbVar.B0;
                if (wb6Var != null) {
                    if (wb6Var.n) {
                        wb6Var.d();
                    } else {
                        wb6Var.h();
                    }
                    lfbVar.B0 = null;
                }
                kfb kfbVar2 = lfbVar.A0;
                if (kfbVar2 != null) {
                    kfbVar2.release(null);
                    lfbVar.A0 = null;
                }
                c40 c40Var3 = lfbVar.G0;
                if (c40Var3 != null) {
                    c40Var3.c = null;
                    c40Var3.b = null;
                    c40Var3.a = false;
                    c40Var3.e = null;
                    c40Var3.f = null;
                    c40Var3.d = null;
                    c40Var3.m();
                    lfbVar.G0 = null;
                }
                if (uri != null) {
                    lfbVar.G0 = c40Var;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        } else if (((kfb) arrayList.get(i)).uri.equals(uri)) {
                            lfbVar.A0 = (kfb) arrayList.remove(i);
                            break;
                        } else {
                            i++;
                        }
                    }
                    kfb kfbVar3 = lfbVar.A0;
                    if (kfbVar3 == null) {
                        kfbVar3 = new kfb(lfbVar, lfbVar.D0, lfbVar.C0);
                        lfbVar.A0 = kfbVar3;
                        kfbVar3.document = document;
                    }
                    kfbVar3.uri = uri;
                    kfbVar3.setSpeed(lfb.B1);
                    c40 c40Var4 = lfbVar.G0;
                    kfb kfbVar4 = lfbVar.A0;
                    c40Var4.c = kfbVar4;
                    c40Var4.a = false;
                    c40Var4.e = lfbVar.z0;
                    c40Var4.f = lfbVar.C0;
                    c40Var4.d = lfbVar.D0;
                    c40Var4.b = null;
                    TLRPC.Document document2 = kfbVar4.document;
                    if (document2 != null) {
                        ke4.J.put(Long.valueOf(document2.id), 3);
                    } else {
                        ConcurrentHashMap concurrentHashMap = ke4.I;
                    }
                    ad4.G(lfbVar.h).h(3, lfbVar.A0.document, null, null, null, null);
                    if (j == 0) {
                        long j3 = lfbVar.t1;
                        if (j3 != 0) {
                            lfbVar.G0.a = true;
                            j2 = j3;
                            fd4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                            ((kfb) lfbVar.G0.c).start(false, lfbVar.A(), uri, j2, lfb.D1, lfb.B1);
                            lfbVar.G0.m();
                        }
                    }
                    j2 = j;
                    fd4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                    ((kfb) lfbVar.G0.c).start(false, lfbVar.A(), uri, j2, lfb.D1, lfb.B1);
                    lfbVar.G0.m();
                } else {
                    fd4.b("StoryViewer requestPlayer: url is null (1)");
                }
            }
            if (uri == null) {
                z = false;
            }
            i(false, z);
            lfbVar.t1 = 0L;
            lfbVar.U();
            return;
        }
        xb6 xb6Var2 = lfbVar.E0;
        if (xb6Var2 != null) {
            xb6Var2.e(0L, null);
        }
        wb6 wb6Var2 = lfbVar.B0;
        if (wb6Var2 != null) {
            if (wb6Var2.n) {
                wb6Var2.d();
            } else {
                wb6Var2.h();
            }
            lfbVar.B0 = null;
        }
        fd4.b("StoryViewer requestPlayer ignored, because closed: " + lfbVar.H0 + ", " + lfbVar.V);
        c40Var.a = false;
        c40Var.c = null;
        c40Var.b = null;
    }

    public final void d(float f) {
        lfb lfbVar = this.d;
        if (lfbVar.s0 != f) {
            lfbVar.s0 = f;
            lfbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        kfb kfbVar;
        lfb lfbVar = this.d;
        if (!lfbVar.f1 && z && lfbVar.l0) {
            lfbVar.l0 = false;
            c40 c40Var = lfbVar.G0;
            if (c40Var != null && (kfbVar = (kfb) c40Var.c) != null) {
                kfbVar.setSeeking(false);
            }
            x88 w = lfbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        lfbVar.f1 = z;
        lfbVar.U();
    }

    public final void g(boolean z) {
        lfb lfbVar = this.d;
        lfbVar.X0 = z;
        lfbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        int i;
        int i2;
        lfb lfbVar = this.d;
        xb6 xb6Var = lfbVar.E0;
        int i3 = 8;
        if (xb6Var != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            xb6Var.setVisibility(i2);
        }
        SurfaceView surfaceView = lfbVar.D0;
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
        dfb dfbVar = lfbVar.C0;
        if (dfbVar != null) {
            if (!z) {
                i3 = 0;
            }
            dfbVar.setVisibility(i3);
        }
    }

    public final void j() {
        int indexOf;
        lfb lfbVar = this.d;
        s8b s8bVar = this.a;
        if (s8bVar != null) {
            if (lfbVar.o0.y0 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(lfbVar.o0.y0);
            if (lfbVar.o0.getCurrentPeerView() == null) {
                indexOf = -1;
            } else {
                indexOf = arrayList.indexOf(lfbVar.o0.getCurrentPeerView().getCurrentDay());
            }
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
                if (!lfbVar.o0.E(true)) {
                    lfbVar.o(false);
                    return;
                }
                lfbVar.o0.H0 = new kza(this, s8bVar, arrayList, (byte) 17);
                return;
            }
            lfbVar.o(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.b);
        int indexOf2 = arrayList2.indexOf(Long.valueOf(lfbVar.o0.getCurrentPeerView().getCurrentPeer()));
        if (indexOf2 >= 0) {
            arrayList2.remove(indexOf2);
            if (!lfbVar.o0.E(true)) {
                lfbVar.o(false);
                return;
            }
            lfbVar.o0.H0 = new p59(this, arrayList2, indexOf2, (byte) 21);
            return;
        }
        lfbVar.o(false);
    }
}
