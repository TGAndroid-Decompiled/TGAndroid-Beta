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
public final class qkb implements ee8 {
    public final keb a;
    public final ArrayList b;
    public final Context c;
    public final zkb d;

    public qkb(zkb zkbVar, keb kebVar, ArrayList arrayList, Context context) {
        this.d = zkbVar;
        this.a = kebVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        zkb zkbVar = this.d;
        if (zkbVar.K == i && zkbVar.J == j) {
            return;
        }
        zkbVar.J = j;
        zkbVar.K = i;
    }

    public final void b(boolean z) {
        int i;
        zkb zkbVar = this.d;
        e eVar = zkbVar.f;
        if (zkbVar.b) {
            if (!zkbVar.c) {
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
        WindowManager.LayoutParams layoutParams = zkbVar.r;
        if (z) {
            i = 48;
        } else {
            i = 16;
        }
        layoutParams.softInputMode = i;
        try {
            zkbVar.n.updateViewLayout(zkbVar.s, layoutParams);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, k40 k40Var) {
        String uri2;
        String uri3;
        long j2;
        ykb ykbVar;
        zkb zkbVar = this.d;
        ArrayList arrayList = zkbVar.M0;
        if (!zkbVar.H0 && zkbVar.V >= 0.9f) {
            Uri uri4 = zkbVar.F0;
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
            if (equals && (ykbVar = zkbVar.A0) != null) {
                if (equals) {
                    zkbVar.G0 = k40Var;
                    k40Var.c = ykbVar;
                    k40Var.b = null;
                    ykbVar.setSpeed(zkb.B1);
                    k40 k40Var2 = zkbVar.G0;
                    k40Var2.a = zkbVar.A0.firstFrameRendered;
                    k40Var2.e = zkbVar.z0;
                    k40Var2.f = zkbVar.C0;
                    k40Var2.d = zkbVar.D0;
                    mf4.b("StoryViewer requestPlayer: same url");
                }
            } else {
                zkbVar.F0 = uri;
                tf6 tf6Var = zkbVar.E0;
                if (tf6Var != null) {
                    tf6Var.e(0L, null);
                }
                sf6 sf6Var = zkbVar.B0;
                if (sf6Var != null) {
                    if (sf6Var.n) {
                        sf6Var.d();
                    } else {
                        sf6Var.h();
                    }
                    zkbVar.B0 = null;
                }
                ykb ykbVar2 = zkbVar.A0;
                if (ykbVar2 != null) {
                    ykbVar2.release(null);
                    zkbVar.A0 = null;
                }
                k40 k40Var3 = zkbVar.G0;
                if (k40Var3 != null) {
                    k40Var3.c = null;
                    k40Var3.b = null;
                    k40Var3.a = false;
                    k40Var3.e = null;
                    k40Var3.f = null;
                    k40Var3.d = null;
                    k40Var3.m();
                    zkbVar.G0 = null;
                }
                if (uri != null) {
                    zkbVar.G0 = k40Var;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        } else if (((ykb) arrayList.get(i)).uri.equals(uri)) {
                            zkbVar.A0 = (ykb) arrayList.remove(i);
                            break;
                        } else {
                            i++;
                        }
                    }
                    ykb ykbVar3 = zkbVar.A0;
                    if (ykbVar3 == null) {
                        ykbVar3 = new ykb(zkbVar, zkbVar.D0, zkbVar.C0);
                        zkbVar.A0 = ykbVar3;
                        ykbVar3.document = document;
                    }
                    ykbVar3.uri = uri;
                    ykbVar3.setSpeed(zkb.B1);
                    k40 k40Var4 = zkbVar.G0;
                    ykb ykbVar4 = zkbVar.A0;
                    k40Var4.c = ykbVar4;
                    k40Var4.a = false;
                    k40Var4.e = zkbVar.z0;
                    k40Var4.f = zkbVar.C0;
                    k40Var4.d = zkbVar.D0;
                    k40Var4.b = null;
                    TLRPC.Document document2 = ykbVar4.document;
                    if (document2 != null) {
                        sg4.J.put(Long.valueOf(document2.id), 3);
                    } else {
                        ConcurrentHashMap concurrentHashMap = sg4.I;
                    }
                    hf4.H(zkbVar.h).i(3, zkbVar.A0.document, null, null, null, null);
                    if (j == 0) {
                        long j3 = zkbVar.t1;
                        if (j3 != 0) {
                            zkbVar.G0.a = true;
                            j2 = j3;
                            mf4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                            ((ykb) zkbVar.G0.c).start(false, zkbVar.A(), uri, j2, zkb.D1, zkb.B1);
                            zkbVar.G0.m();
                        }
                    }
                    j2 = j;
                    mf4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                    ((ykb) zkbVar.G0.c).start(false, zkbVar.A(), uri, j2, zkb.D1, zkb.B1);
                    zkbVar.G0.m();
                } else {
                    mf4.b("StoryViewer requestPlayer: url is null (1)");
                }
            }
            if (uri == null) {
                z = false;
            }
            i(false, z);
            zkbVar.t1 = 0L;
            zkbVar.U();
            return;
        }
        tf6 tf6Var2 = zkbVar.E0;
        if (tf6Var2 != null) {
            tf6Var2.e(0L, null);
        }
        sf6 sf6Var2 = zkbVar.B0;
        if (sf6Var2 != null) {
            if (sf6Var2.n) {
                sf6Var2.d();
            } else {
                sf6Var2.h();
            }
            zkbVar.B0 = null;
        }
        mf4.b("StoryViewer requestPlayer ignored, because closed: " + zkbVar.H0 + ", " + zkbVar.V);
        k40Var.a = false;
        k40Var.c = null;
        k40Var.b = null;
    }

    public final void d(float f) {
        zkb zkbVar = this.d;
        if (zkbVar.s0 != f) {
            zkbVar.s0 = f;
            zkbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        ykb ykbVar;
        zkb zkbVar = this.d;
        if (!zkbVar.f1 && z && zkbVar.l0) {
            zkbVar.l0 = false;
            k40 k40Var = zkbVar.G0;
            if (k40Var != null && (ykbVar = (ykb) k40Var.c) != null) {
                ykbVar.setSeeking(false);
            }
            ie8 w = zkbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        zkbVar.f1 = z;
        zkbVar.U();
    }

    public final void g(boolean z) {
        zkb zkbVar = this.d;
        zkbVar.X0 = z;
        zkbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.u(dialog);
    }

    public final void i(boolean z, boolean z2) {
        int i;
        int i2;
        zkb zkbVar = this.d;
        tf6 tf6Var = zkbVar.E0;
        int i3 = 8;
        if (tf6Var != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            tf6Var.setVisibility(i2);
        }
        SurfaceView surfaceView = zkbVar.D0;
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
        rkb rkbVar = zkbVar.C0;
        if (rkbVar != null) {
            if (!z) {
                i3 = 0;
            }
            rkbVar.setVisibility(i3);
        }
    }

    public final void j() {
        int indexOf;
        zkb zkbVar = this.d;
        keb kebVar = this.a;
        if (kebVar != null) {
            if (zkbVar.o0.y0 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(zkbVar.o0.y0);
            if (zkbVar.o0.getCurrentPeerView() == null) {
                indexOf = -1;
            } else {
                indexOf = arrayList.indexOf(zkbVar.o0.getCurrentPeerView().getCurrentDay());
            }
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
                if (!zkbVar.o0.E(true)) {
                    zkbVar.o(false);
                    return;
                }
                zkbVar.o0.H0 = new n0b(this, kebVar, arrayList, (byte) 25);
                return;
            }
            zkbVar.o(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.b);
        int indexOf2 = arrayList2.indexOf(Long.valueOf(zkbVar.o0.getCurrentPeerView().getCurrentPeer()));
        if (indexOf2 >= 0) {
            arrayList2.remove(indexOf2);
            if (!zkbVar.o0.E(true)) {
                zkbVar.o(false);
                return;
            }
            zkbVar.o0.H0 = new qz8(this, arrayList2, indexOf2, (byte) 24);
            return;
        }
        zkbVar.o(false);
    }
}
