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
public final class emb implements af8 {
    public final ufb a;
    public final ArrayList b;
    public final Context c;
    public final nmb d;

    public emb(nmb nmbVar, ufb ufbVar, ArrayList arrayList, Context context) {
        this.d = nmbVar;
        this.a = ufbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        nmb nmbVar = this.d;
        if (nmbVar.K == i && nmbVar.J == j) {
            return;
        }
        nmbVar.J = j;
        nmbVar.K = i;
    }

    public final void b(boolean z) {
        int i;
        nmb nmbVar = this.d;
        e eVar = nmbVar.f;
        if (nmbVar.b) {
            if (!nmbVar.c) {
                if (z) {
                    bm.X2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                } else {
                    bm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                }
            }
            return;
        }
        WindowManager.LayoutParams layoutParams = nmbVar.r;
        if (z) {
            i = 48;
        } else {
            i = 16;
        }
        layoutParams.softInputMode = i;
        try {
            nmbVar.n.updateViewLayout(nmbVar.s, layoutParams);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, k40 k40Var) {
        String uri2;
        String uri3;
        long j2;
        mmb mmbVar;
        nmb nmbVar = this.d;
        ArrayList arrayList = nmbVar.M0;
        if (!nmbVar.H0 && nmbVar.V >= 0.9f) {
            Uri uri4 = nmbVar.F0;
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
            if (equals && (mmbVar = nmbVar.A0) != null) {
                if (equals) {
                    nmbVar.G0 = k40Var;
                    k40Var.c = mmbVar;
                    k40Var.b = null;
                    mmbVar.setSpeed(nmb.B1);
                    k40 k40Var2 = nmbVar.G0;
                    k40Var2.a = nmbVar.A0.firstFrameRendered;
                    k40Var2.e = nmbVar.z0;
                    k40Var2.f = nmbVar.C0;
                    k40Var2.d = nmbVar.D0;
                    bg4.b("StoryViewer requestPlayer: same url");
                }
            } else {
                nmbVar.F0 = uri;
                qg6 qg6Var = nmbVar.E0;
                if (qg6Var != null) {
                    qg6Var.e(0L, null);
                }
                pg6 pg6Var = nmbVar.B0;
                if (pg6Var != null) {
                    if (pg6Var.n) {
                        pg6Var.d();
                    } else {
                        pg6Var.h();
                    }
                    nmbVar.B0 = null;
                }
                mmb mmbVar2 = nmbVar.A0;
                if (mmbVar2 != null) {
                    mmbVar2.release(null);
                    nmbVar.A0 = null;
                }
                k40 k40Var3 = nmbVar.G0;
                if (k40Var3 != null) {
                    k40Var3.c = null;
                    k40Var3.b = null;
                    k40Var3.a = false;
                    k40Var3.e = null;
                    k40Var3.f = null;
                    k40Var3.d = null;
                    k40Var3.m();
                    nmbVar.G0 = null;
                }
                if (uri != null) {
                    nmbVar.G0 = k40Var;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        } else if (((mmb) arrayList.get(i)).uri.equals(uri)) {
                            nmbVar.A0 = (mmb) arrayList.remove(i);
                            break;
                        } else {
                            i++;
                        }
                    }
                    mmb mmbVar3 = nmbVar.A0;
                    if (mmbVar3 == null) {
                        mmbVar3 = new mmb(nmbVar, nmbVar.D0, nmbVar.C0);
                        nmbVar.A0 = mmbVar3;
                        mmbVar3.document = document;
                    }
                    mmbVar3.uri = uri;
                    mmbVar3.setSpeed(nmb.B1);
                    k40 k40Var4 = nmbVar.G0;
                    mmb mmbVar4 = nmbVar.A0;
                    k40Var4.c = mmbVar4;
                    k40Var4.a = false;
                    k40Var4.e = nmbVar.z0;
                    k40Var4.f = nmbVar.C0;
                    k40Var4.d = nmbVar.D0;
                    k40Var4.b = null;
                    TLRPC.Document document2 = mmbVar4.document;
                    if (document2 != null) {
                        hh4.J.put(Long.valueOf(document2.id), 3);
                    } else {
                        ConcurrentHashMap concurrentHashMap = hh4.I;
                    }
                    wf4.H(nmbVar.h).i(3, nmbVar.A0.document, null, null, null, null);
                    if (j == 0) {
                        long j3 = nmbVar.t1;
                        if (j3 != 0) {
                            nmbVar.G0.a = true;
                            j2 = j3;
                            bg4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                            ((mmb) nmbVar.G0.c).start(false, nmbVar.A(), uri, j2, nmb.D1, nmb.B1);
                            nmbVar.G0.m();
                        }
                    }
                    j2 = j;
                    bg4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                    ((mmb) nmbVar.G0.c).start(false, nmbVar.A(), uri, j2, nmb.D1, nmb.B1);
                    nmbVar.G0.m();
                } else {
                    bg4.b("StoryViewer requestPlayer: url is null (1)");
                }
            }
            if (uri == null) {
                z = false;
            }
            i(false, z);
            nmbVar.t1 = 0L;
            nmbVar.U();
            return;
        }
        qg6 qg6Var2 = nmbVar.E0;
        if (qg6Var2 != null) {
            qg6Var2.e(0L, null);
        }
        pg6 pg6Var2 = nmbVar.B0;
        if (pg6Var2 != null) {
            if (pg6Var2.n) {
                pg6Var2.d();
            } else {
                pg6Var2.h();
            }
            nmbVar.B0 = null;
        }
        bg4.b("StoryViewer requestPlayer ignored, because closed: " + nmbVar.H0 + ", " + nmbVar.V);
        k40Var.a = false;
        k40Var.c = null;
        k40Var.b = null;
    }

    public final void d(float f) {
        nmb nmbVar = this.d;
        if (nmbVar.s0 != f) {
            nmbVar.s0 = f;
            nmbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        mmb mmbVar;
        nmb nmbVar = this.d;
        if (!nmbVar.f1 && z && nmbVar.l0) {
            nmbVar.l0 = false;
            k40 k40Var = nmbVar.G0;
            if (k40Var != null && (mmbVar = (mmb) k40Var.c) != null) {
                mmbVar.setSeeking(false);
            }
            ef8 w = nmbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        nmbVar.f1 = z;
        nmbVar.U();
    }

    public final void g(boolean z) {
        nmb nmbVar = this.d;
        nmbVar.X0 = z;
        nmbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        int i;
        int i2;
        nmb nmbVar = this.d;
        qg6 qg6Var = nmbVar.E0;
        int i3 = 8;
        if (qg6Var != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            qg6Var.setVisibility(i2);
        }
        SurfaceView surfaceView = nmbVar.D0;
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
        fmb fmbVar = nmbVar.C0;
        if (fmbVar != null) {
            if (!z) {
                i3 = 0;
            }
            fmbVar.setVisibility(i3);
        }
    }

    public final void j() {
        int indexOf;
        nmb nmbVar = this.d;
        ufb ufbVar = this.a;
        if (ufbVar != null) {
            if (nmbVar.o0.y0 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(nmbVar.o0.y0);
            if (nmbVar.o0.getCurrentPeerView() == null) {
                indexOf = -1;
            } else {
                indexOf = arrayList.indexOf(nmbVar.o0.getCurrentPeerView().getCurrentDay());
            }
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
                if (!nmbVar.o0.E(true)) {
                    nmbVar.o(false);
                    return;
                }
                nmbVar.o0.H0 = new jza(this, ufbVar, arrayList, (byte) 28);
                return;
            }
            nmbVar.o(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.b);
        int indexOf2 = arrayList2.indexOf(Long.valueOf(nmbVar.o0.getCurrentPeerView().getCurrentPeer()));
        if (indexOf2 >= 0) {
            arrayList2.remove(indexOf2);
            if (!nmbVar.o0.E(true)) {
                nmbVar.o(false);
                return;
            }
            nmbVar.o0.H0 = new iy8(this, arrayList2, indexOf2, (byte) 25);
            return;
        }
        nmbVar.o(false);
    }
}
