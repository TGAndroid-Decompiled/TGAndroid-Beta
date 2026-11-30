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
public final class agb implements p98 {
    public final s9b a;
    public final ArrayList b;
    public final Context c;
    public final jgb d;

    public agb(jgb jgbVar, s9b s9bVar, ArrayList arrayList, Context context) {
        this.d = jgbVar;
        this.a = s9bVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        jgb jgbVar = this.d;
        if (jgbVar.K == i && jgbVar.J == j) {
            return;
        }
        jgbVar.J = j;
        jgbVar.K = i;
    }

    public final void b(boolean z) {
        int i;
        jgb jgbVar = this.d;
        e eVar = jgbVar.f;
        if (jgbVar.b) {
            if (!jgbVar.c) {
                if (z) {
                    hl.V2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                } else {
                    hl.W2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                }
            }
            return;
        }
        WindowManager.LayoutParams layoutParams = jgbVar.r;
        if (z) {
            i = 48;
        } else {
            i = 16;
        }
        layoutParams.softInputMode = i;
        try {
            jgbVar.n.updateViewLayout(jgbVar.s, layoutParams);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, c30 c30Var) {
        String uri2;
        String uri3;
        long j2;
        igb igbVar;
        jgb jgbVar = this.d;
        ArrayList arrayList = jgbVar.M0;
        if (!jgbVar.H0 && jgbVar.V >= 0.9f) {
            Uri uri4 = jgbVar.F0;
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
            if (equals && (igbVar = jgbVar.A0) != null) {
                if (equals) {
                    jgbVar.G0 = c30Var;
                    c30Var.c = igbVar;
                    c30Var.b = null;
                    igbVar.setSpeed(jgb.B1);
                    c30 c30Var2 = jgbVar.G0;
                    c30Var2.a = jgbVar.A0.firstFrameRendered;
                    c30Var2.e = jgbVar.z0;
                    c30Var2.f = jgbVar.C0;
                    c30Var2.d = jgbVar.D0;
                    ed4.b("StoryViewer requestPlayer: same url");
                }
            } else {
                jgbVar.F0 = uri;
                gc6 gc6Var = jgbVar.E0;
                if (gc6Var != null) {
                    gc6Var.e(0L, null);
                }
                fc6 fc6Var = jgbVar.B0;
                if (fc6Var != null) {
                    if (fc6Var.n) {
                        fc6Var.d();
                    } else {
                        fc6Var.h();
                    }
                    jgbVar.B0 = null;
                }
                igb igbVar2 = jgbVar.A0;
                if (igbVar2 != null) {
                    igbVar2.release(null);
                    jgbVar.A0 = null;
                }
                c30 c30Var3 = jgbVar.G0;
                if (c30Var3 != null) {
                    c30Var3.c = null;
                    c30Var3.b = null;
                    c30Var3.a = false;
                    c30Var3.e = null;
                    c30Var3.f = null;
                    c30Var3.d = null;
                    c30Var3.m();
                    jgbVar.G0 = null;
                }
                if (uri != null) {
                    jgbVar.G0 = c30Var;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        } else if (((igb) arrayList.get(i)).uri.equals(uri)) {
                            jgbVar.A0 = (igb) arrayList.remove(i);
                            break;
                        } else {
                            i++;
                        }
                    }
                    igb igbVar3 = jgbVar.A0;
                    if (igbVar3 == null) {
                        igbVar3 = new igb(jgbVar, jgbVar.D0, jgbVar.C0);
                        jgbVar.A0 = igbVar3;
                        igbVar3.document = document;
                    }
                    igbVar3.uri = uri;
                    igbVar3.setSpeed(jgb.B1);
                    c30 c30Var4 = jgbVar.G0;
                    igb igbVar4 = jgbVar.A0;
                    c30Var4.c = igbVar4;
                    c30Var4.a = false;
                    c30Var4.e = jgbVar.z0;
                    c30Var4.f = jgbVar.C0;
                    c30Var4.d = jgbVar.D0;
                    c30Var4.b = null;
                    TLRPC.Document document2 = igbVar4.document;
                    if (document2 != null) {
                        je4.J.put(Long.valueOf(document2.id), 3);
                    } else {
                        ConcurrentHashMap concurrentHashMap = je4.I;
                    }
                    zc4.H(jgbVar.h).i(3, jgbVar.A0.document, null, null, null, null);
                    if (j == 0) {
                        long j3 = jgbVar.t1;
                        if (j3 != 0) {
                            jgbVar.G0.a = true;
                            j2 = j3;
                            ed4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                            ((igb) jgbVar.G0.c).start(false, jgbVar.A(), uri, j2, jgb.D1, jgb.B1);
                            jgbVar.G0.m();
                        }
                    }
                    j2 = j;
                    ed4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                    ((igb) jgbVar.G0.c).start(false, jgbVar.A(), uri, j2, jgb.D1, jgb.B1);
                    jgbVar.G0.m();
                } else {
                    ed4.b("StoryViewer requestPlayer: url is null (1)");
                }
            }
            if (uri == null) {
                z = false;
            }
            i(false, z);
            jgbVar.t1 = 0L;
            jgbVar.U();
            return;
        }
        gc6 gc6Var2 = jgbVar.E0;
        if (gc6Var2 != null) {
            gc6Var2.e(0L, null);
        }
        fc6 fc6Var2 = jgbVar.B0;
        if (fc6Var2 != null) {
            if (fc6Var2.n) {
                fc6Var2.d();
            } else {
                fc6Var2.h();
            }
            jgbVar.B0 = null;
        }
        ed4.b("StoryViewer requestPlayer ignored, because closed: " + jgbVar.H0 + ", " + jgbVar.V);
        c30Var.a = false;
        c30Var.c = null;
        c30Var.b = null;
    }

    public final void d(float f) {
        jgb jgbVar = this.d;
        if (jgbVar.s0 != f) {
            jgbVar.s0 = f;
            jgbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        igb igbVar;
        jgb jgbVar = this.d;
        if (!jgbVar.f1 && z && jgbVar.l0) {
            jgbVar.l0 = false;
            c30 c30Var = jgbVar.G0;
            if (c30Var != null && (igbVar = (igb) c30Var.c) != null) {
                igbVar.setSeeking(false);
            }
            t98 w = jgbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        jgbVar.f1 = z;
        jgbVar.U();
    }

    public final void g(boolean z) {
        jgb jgbVar = this.d;
        jgbVar.X0 = z;
        jgbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        int i;
        int i2;
        jgb jgbVar = this.d;
        gc6 gc6Var = jgbVar.E0;
        int i3 = 8;
        if (gc6Var != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            gc6Var.setVisibility(i2);
        }
        SurfaceView surfaceView = jgbVar.D0;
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
        bgb bgbVar = jgbVar.C0;
        if (bgbVar != null) {
            if (!z) {
                i3 = 0;
            }
            bgbVar.setVisibility(i3);
        }
    }

    public final void j() {
        int indexOf;
        jgb jgbVar = this.d;
        s9b s9bVar = this.a;
        if (s9bVar != null) {
            if (jgbVar.o0.y0 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(jgbVar.o0.y0);
            if (jgbVar.o0.getCurrentPeerView() == null) {
                indexOf = -1;
            } else {
                indexOf = arrayList.indexOf(jgbVar.o0.getCurrentPeerView().getCurrentDay());
            }
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
                if (!jgbVar.o0.E(true)) {
                    jgbVar.o(false);
                    return;
                }
                jgbVar.o0.H0 = new lwa(this, s9bVar, arrayList, (byte) 23);
                return;
            }
            jgbVar.o(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.b);
        int indexOf2 = arrayList2.indexOf(Long.valueOf(jgbVar.o0.getCurrentPeerView().getCurrentPeer()));
        if (indexOf2 >= 0) {
            arrayList2.remove(indexOf2);
            if (!jgbVar.o0.E(true)) {
                jgbVar.o(false);
                return;
            }
            jgbVar.o0.H0 = new o69(this, arrayList2, indexOf2, (byte) 21);
            return;
        }
        jgbVar.o(false);
    }
}
