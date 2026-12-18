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
public final class bub implements tl8 {
    public final onb a;
    public final ArrayList b;
    public final Context c;
    public final kub d;

    public bub(kub kubVar, onb onbVar, ArrayList arrayList, Context context) {
        this.d = kubVar;
        this.a = onbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        kub kubVar = this.d;
        if (kubVar.N == i && kubVar.M == j) {
            return;
        }
        kubVar.M = j;
        kubVar.N = i;
    }

    public final void b(boolean z) {
        int i;
        kub kubVar = this.d;
        e eVar = kubVar.f;
        if (kubVar.b) {
            if (!kubVar.c) {
                if (z) {
                    cm.X2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                } else {
                    cm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                }
            }
            return;
        }
        WindowManager.LayoutParams layoutParams = kubVar.r;
        if (z) {
            i = 48;
        } else {
            i = 16;
        }
        layoutParams.softInputMode = i;
        try {
            kubVar.n.updateViewLayout(kubVar.s, layoutParams);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, u40 u40Var) {
        String uri2;
        String uri3;
        long j2;
        jub jubVar;
        kub kubVar = this.d;
        ArrayList arrayList = kubVar.P0;
        if (!kubVar.K0 && kubVar.Y >= 0.9f) {
            Uri uri4 = kubVar.I0;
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
            if (equals && (jubVar = kubVar.D0) != null) {
                if (equals) {
                    kubVar.J0 = u40Var;
                    u40Var.c = jubVar;
                    u40Var.b = null;
                    jubVar.setSpeed(kub.E1);
                    u40 u40Var2 = kubVar.J0;
                    u40Var2.a = kubVar.D0.firstFrameRendered;
                    u40Var2.e = kubVar.C0;
                    u40Var2.f = kubVar.F0;
                    u40Var2.d = kubVar.G0;
                    pj4.b("StoryViewer requestPlayer: same url");
                }
            } else {
                kubVar.I0 = uri;
                xl6 xl6Var = kubVar.H0;
                if (xl6Var != null) {
                    xl6Var.e(0L, null);
                }
                wl6 wl6Var = kubVar.E0;
                if (wl6Var != null) {
                    if (wl6Var.n) {
                        wl6Var.d();
                    } else {
                        wl6Var.h();
                    }
                    kubVar.E0 = null;
                }
                jub jubVar2 = kubVar.D0;
                if (jubVar2 != null) {
                    jubVar2.release(null);
                    kubVar.D0 = null;
                }
                u40 u40Var3 = kubVar.J0;
                if (u40Var3 != null) {
                    u40Var3.c = null;
                    u40Var3.b = null;
                    u40Var3.a = false;
                    u40Var3.e = null;
                    u40Var3.f = null;
                    u40Var3.d = null;
                    u40Var3.m();
                    kubVar.J0 = null;
                }
                if (uri != null) {
                    kubVar.J0 = u40Var;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        } else if (((jub) arrayList.get(i)).uri.equals(uri)) {
                            kubVar.D0 = (jub) arrayList.remove(i);
                            break;
                        } else {
                            i++;
                        }
                    }
                    jub jubVar3 = kubVar.D0;
                    if (jubVar3 == null) {
                        jubVar3 = new jub(kubVar, kubVar.G0, kubVar.F0);
                        kubVar.D0 = jubVar3;
                        jubVar3.document = document;
                    }
                    jubVar3.uri = uri;
                    jubVar3.setSpeed(kub.E1);
                    u40 u40Var4 = kubVar.J0;
                    jub jubVar4 = kubVar.D0;
                    u40Var4.c = jubVar4;
                    u40Var4.a = false;
                    u40Var4.e = kubVar.C0;
                    u40Var4.f = kubVar.F0;
                    u40Var4.d = kubVar.G0;
                    u40Var4.b = null;
                    TLRPC.Document document2 = jubVar4.document;
                    if (document2 != null) {
                        xk4.M.put(Long.valueOf(document2.id), 3);
                    } else {
                        ConcurrentHashMap concurrentHashMap = xk4.L;
                    }
                    kj4.H(kubVar.h).i(3, kubVar.D0.document, null, null, null, null);
                    if (j == 0) {
                        long j3 = kubVar.w1;
                        if (j3 != 0) {
                            kubVar.J0.a = true;
                            j2 = j3;
                            pj4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                            ((jub) kubVar.J0.c).start(false, kubVar.A(), uri, j2, kub.G1, kub.E1);
                            kubVar.J0.m();
                        }
                    }
                    j2 = j;
                    pj4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                    ((jub) kubVar.J0.c).start(false, kubVar.A(), uri, j2, kub.G1, kub.E1);
                    kubVar.J0.m();
                } else {
                    pj4.b("StoryViewer requestPlayer: url is null (1)");
                }
            }
            if (uri == null) {
                z = false;
            }
            i(false, z);
            kubVar.w1 = 0L;
            kubVar.U();
            return;
        }
        xl6 xl6Var2 = kubVar.H0;
        if (xl6Var2 != null) {
            xl6Var2.e(0L, null);
        }
        wl6 wl6Var2 = kubVar.E0;
        if (wl6Var2 != null) {
            if (wl6Var2.n) {
                wl6Var2.d();
            } else {
                wl6Var2.h();
            }
            kubVar.E0 = null;
        }
        pj4.b("StoryViewer requestPlayer ignored, because closed: " + kubVar.K0 + ", " + kubVar.Y);
        u40Var.a = false;
        u40Var.c = null;
        u40Var.b = null;
    }

    public final void d(float f) {
        kub kubVar = this.d;
        if (kubVar.v0 != f) {
            kubVar.v0 = f;
            kubVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.p1 = false;
    }

    public final void f(boolean z) {
        jub jubVar;
        kub kubVar = this.d;
        if (!kubVar.i1 && z && kubVar.o0) {
            kubVar.o0 = false;
            u40 u40Var = kubVar.J0;
            if (u40Var != null && (jubVar = (jub) u40Var.c) != null) {
                jubVar.setSeeking(false);
            }
            xl8 x = kubVar.x();
            if (x != null) {
                x.invalidate();
            }
        }
        kubVar.i1 = z;
        kubVar.U();
    }

    public final void g(boolean z) {
        kub kubVar = this.d;
        kubVar.a1 = z;
        kubVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        int i;
        int i2;
        kub kubVar = this.d;
        xl6 xl6Var = kubVar.H0;
        int i3 = 8;
        if (xl6Var != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            xl6Var.setVisibility(i2);
        }
        SurfaceView surfaceView = kubVar.G0;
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
        cub cubVar = kubVar.F0;
        if (cubVar != null) {
            if (!z) {
                i3 = 0;
            }
            cubVar.setVisibility(i3);
        }
    }

    public final void j() {
        int indexOf;
        kub kubVar = this.d;
        onb onbVar = this.a;
        if (onbVar != null) {
            if (kubVar.r0.B0 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(kubVar.r0.B0);
            if (kubVar.r0.getCurrentPeerView() == null) {
                indexOf = -1;
            } else {
                indexOf = arrayList.indexOf(kubVar.r0.getCurrentPeerView().getCurrentDay());
            }
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
                if (!kubVar.r0.E(true)) {
                    kubVar.o(false);
                    return;
                }
                kubVar.r0.K0 = new hsb(this, onbVar, arrayList, (byte) 1);
                return;
            }
            kubVar.o(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.b);
        int indexOf2 = arrayList2.indexOf(Long.valueOf(kubVar.r0.getCurrentPeerView().getCurrentPeer()));
        if (indexOf2 >= 0) {
            arrayList2.remove(indexOf2);
            if (!kubVar.r0.E(true)) {
                kubVar.o(false);
                return;
            }
            kubVar.r0.K0 = new e59(this, arrayList2, indexOf2, (byte) 25);
            return;
        }
        kubVar.o(false);
    }
}
