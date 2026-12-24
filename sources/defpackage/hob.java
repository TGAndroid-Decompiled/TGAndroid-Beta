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
public final class hob implements rg8 {
    public final rhb a;
    public final ArrayList b;
    public final Context c;
    public final qob d;

    public hob(qob qobVar, rhb rhbVar, ArrayList arrayList, Context context) {
        this.d = qobVar;
        this.a = rhbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        qob qobVar = this.d;
        if (qobVar.K == i && qobVar.J == j) {
            return;
        }
        qobVar.J = j;
        qobVar.K = i;
    }

    public final void b(boolean z) {
        int i;
        qob qobVar = this.d;
        e eVar = qobVar.f;
        if (qobVar.b) {
            if (!qobVar.c) {
                if (z) {
                    bm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                } else {
                    bm.Z2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                }
            }
            return;
        }
        WindowManager.LayoutParams layoutParams = qobVar.r;
        if (z) {
            i = 48;
        } else {
            i = 16;
        }
        layoutParams.softInputMode = i;
        try {
            qobVar.n.updateViewLayout(qobVar.s, layoutParams);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, k40 k40Var) {
        String uri2;
        String uri3;
        long j2;
        pob pobVar;
        qob qobVar = this.d;
        ArrayList arrayList = qobVar.M0;
        if (!qobVar.H0 && qobVar.V >= 0.9f) {
            Uri uri4 = qobVar.F0;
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
            if (equals && (pobVar = qobVar.A0) != null) {
                if (equals) {
                    qobVar.G0 = k40Var;
                    k40Var.c = pobVar;
                    k40Var.b = null;
                    pobVar.setSpeed(qob.B1);
                    k40 k40Var2 = qobVar.G0;
                    k40Var2.a = qobVar.A0.firstFrameRendered;
                    k40Var2.e = qobVar.z0;
                    k40Var2.f = qobVar.C0;
                    k40Var2.d = qobVar.D0;
                    zf4.b("StoryViewer requestPlayer: same url");
                }
            } else {
                qobVar.F0 = uri;
                fh6 fh6Var = qobVar.E0;
                if (fh6Var != null) {
                    fh6Var.e(0L, null);
                }
                eh6 eh6Var = qobVar.B0;
                if (eh6Var != null) {
                    if (eh6Var.n) {
                        eh6Var.d();
                    } else {
                        eh6Var.h();
                    }
                    qobVar.B0 = null;
                }
                pob pobVar2 = qobVar.A0;
                if (pobVar2 != null) {
                    pobVar2.release(null);
                    qobVar.A0 = null;
                }
                k40 k40Var3 = qobVar.G0;
                if (k40Var3 != null) {
                    k40Var3.c = null;
                    k40Var3.b = null;
                    k40Var3.a = false;
                    k40Var3.e = null;
                    k40Var3.f = null;
                    k40Var3.d = null;
                    k40Var3.m();
                    qobVar.G0 = null;
                }
                if (uri != null) {
                    qobVar.G0 = k40Var;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        } else if (((pob) arrayList.get(i)).uri.equals(uri)) {
                            qobVar.A0 = (pob) arrayList.remove(i);
                            break;
                        } else {
                            i++;
                        }
                    }
                    pob pobVar3 = qobVar.A0;
                    if (pobVar3 == null) {
                        pobVar3 = new pob(qobVar, qobVar.D0, qobVar.C0);
                        qobVar.A0 = pobVar3;
                        pobVar3.document = document;
                    }
                    pobVar3.uri = uri;
                    pobVar3.setSpeed(qob.B1);
                    k40 k40Var4 = qobVar.G0;
                    pob pobVar4 = qobVar.A0;
                    k40Var4.c = pobVar4;
                    k40Var4.a = false;
                    k40Var4.e = qobVar.z0;
                    k40Var4.f = qobVar.C0;
                    k40Var4.d = qobVar.D0;
                    k40Var4.b = null;
                    TLRPC.Document document2 = pobVar4.document;
                    if (document2 != null) {
                        fh4.J.put(Long.valueOf(document2.id), 3);
                    } else {
                        ConcurrentHashMap concurrentHashMap = fh4.I;
                    }
                    uf4.I(qobVar.h).i(3, qobVar.A0.document, null, null, null, null);
                    if (j == 0) {
                        long j3 = qobVar.t1;
                        if (j3 != 0) {
                            qobVar.G0.a = true;
                            j2 = j3;
                            zf4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                            ((pob) qobVar.G0.c).start(false, qobVar.A(), uri, j2, qob.D1, qob.B1);
                            qobVar.G0.m();
                        }
                    }
                    j2 = j;
                    zf4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                    ((pob) qobVar.G0.c).start(false, qobVar.A(), uri, j2, qob.D1, qob.B1);
                    qobVar.G0.m();
                } else {
                    zf4.b("StoryViewer requestPlayer: url is null (1)");
                }
            }
            if (uri == null) {
                z = false;
            }
            i(false, z);
            qobVar.t1 = 0L;
            qobVar.U();
            return;
        }
        fh6 fh6Var2 = qobVar.E0;
        if (fh6Var2 != null) {
            fh6Var2.e(0L, null);
        }
        eh6 eh6Var2 = qobVar.B0;
        if (eh6Var2 != null) {
            if (eh6Var2.n) {
                eh6Var2.d();
            } else {
                eh6Var2.h();
            }
            qobVar.B0 = null;
        }
        zf4.b("StoryViewer requestPlayer ignored, because closed: " + qobVar.H0 + ", " + qobVar.V);
        k40Var.a = false;
        k40Var.c = null;
        k40Var.b = null;
    }

    public final void d(float f) {
        qob qobVar = this.d;
        if (qobVar.s0 != f) {
            qobVar.s0 = f;
            qobVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        pob pobVar;
        qob qobVar = this.d;
        if (!qobVar.f1 && z && qobVar.l0) {
            qobVar.l0 = false;
            k40 k40Var = qobVar.G0;
            if (k40Var != null && (pobVar = (pob) k40Var.c) != null) {
                pobVar.setSeeking(false);
            }
            vg8 x = qobVar.x();
            if (x != null) {
                x.invalidate();
            }
        }
        qobVar.f1 = z;
        qobVar.U();
    }

    public final void g(boolean z) {
        qob qobVar = this.d;
        qobVar.X0 = z;
        qobVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        int i;
        int i2;
        qob qobVar = this.d;
        fh6 fh6Var = qobVar.E0;
        int i3 = 8;
        if (fh6Var != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            fh6Var.setVisibility(i2);
        }
        SurfaceView surfaceView = qobVar.D0;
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
        iob iobVar = qobVar.C0;
        if (iobVar != null) {
            if (!z) {
                i3 = 0;
            }
            iobVar.setVisibility(i3);
        }
    }

    public final void j() {
        int indexOf;
        qob qobVar = this.d;
        rhb rhbVar = this.a;
        if (rhbVar != null) {
            if (qobVar.o0.y0 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(qobVar.o0.y0);
            if (qobVar.o0.getCurrentPeerView() == null) {
                indexOf = -1;
            } else {
                indexOf = arrayList.indexOf(qobVar.o0.getCurrentPeerView().getCurrentDay());
            }
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
                if (!qobVar.o0.E(true)) {
                    qobVar.o(false);
                    return;
                }
                qobVar.o0.H0 = new djb(this, rhbVar, arrayList, (byte) 6);
                return;
            }
            qobVar.o(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.b);
        int indexOf2 = arrayList2.indexOf(Long.valueOf(qobVar.o0.getCurrentPeerView().getCurrentPeer()));
        if (indexOf2 >= 0) {
            arrayList2.remove(indexOf2);
            if (!qobVar.o0.E(true)) {
                qobVar.o(false);
                return;
            }
            qobVar.o0.H0 = new b29(this, arrayList2, indexOf2, (byte) 24);
            return;
        }
        qobVar.o(false);
    }
}
