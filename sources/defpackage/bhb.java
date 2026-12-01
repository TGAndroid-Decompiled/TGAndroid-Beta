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
public final class bhb implements pa8 {
    public final tab a;
    public final ArrayList b;
    public final Context c;
    public final khb d;

    public bhb(khb khbVar, tab tabVar, ArrayList arrayList, Context context) {
        this.d = khbVar;
        this.a = tabVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        khb khbVar = this.d;
        if (khbVar.K == i && khbVar.J == j) {
            return;
        }
        khbVar.J = j;
        khbVar.K = i;
    }

    public final void b(boolean z) {
        int i;
        khb khbVar = this.d;
        e eVar = khbVar.f;
        if (khbVar.b) {
            if (!khbVar.c) {
                if (z) {
                    gl.V2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                } else {
                    gl.W2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                }
            }
            return;
        }
        WindowManager.LayoutParams layoutParams = khbVar.r;
        if (z) {
            i = 48;
        } else {
            i = 16;
        }
        layoutParams.softInputMode = i;
        try {
            khbVar.n.updateViewLayout(khbVar.s, layoutParams);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, m30 m30Var) {
        String uri2;
        String uri3;
        long j2;
        jhb jhbVar;
        khb khbVar = this.d;
        ArrayList arrayList = khbVar.M0;
        if (!khbVar.H0 && khbVar.V >= 0.9f) {
            Uri uri4 = khbVar.F0;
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
            if (equals && (jhbVar = khbVar.A0) != null) {
                if (equals) {
                    khbVar.G0 = m30Var;
                    m30Var.c = jhbVar;
                    m30Var.b = null;
                    jhbVar.setSpeed(khb.B1);
                    m30 m30Var2 = khbVar.G0;
                    m30Var2.a = khbVar.A0.firstFrameRendered;
                    m30Var2.e = khbVar.z0;
                    m30Var2.f = khbVar.C0;
                    m30Var2.d = khbVar.D0;
                    zd4.b("StoryViewer requestPlayer: same url");
                }
            } else {
                khbVar.F0 = uri;
                dd6 dd6Var = khbVar.E0;
                if (dd6Var != null) {
                    dd6Var.e(0L, null);
                }
                cd6 cd6Var = khbVar.B0;
                if (cd6Var != null) {
                    if (cd6Var.n) {
                        cd6Var.d();
                    } else {
                        cd6Var.h();
                    }
                    khbVar.B0 = null;
                }
                jhb jhbVar2 = khbVar.A0;
                if (jhbVar2 != null) {
                    jhbVar2.release(null);
                    khbVar.A0 = null;
                }
                m30 m30Var3 = khbVar.G0;
                if (m30Var3 != null) {
                    m30Var3.c = null;
                    m30Var3.b = null;
                    m30Var3.a = false;
                    m30Var3.e = null;
                    m30Var3.f = null;
                    m30Var3.d = null;
                    m30Var3.m();
                    khbVar.G0 = null;
                }
                if (uri != null) {
                    khbVar.G0 = m30Var;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        } else if (((jhb) arrayList.get(i)).uri.equals(uri)) {
                            khbVar.A0 = (jhb) arrayList.remove(i);
                            break;
                        } else {
                            i++;
                        }
                    }
                    jhb jhbVar3 = khbVar.A0;
                    if (jhbVar3 == null) {
                        jhbVar3 = new jhb(khbVar, khbVar.D0, khbVar.C0);
                        khbVar.A0 = jhbVar3;
                        jhbVar3.document = document;
                    }
                    jhbVar3.uri = uri;
                    jhbVar3.setSpeed(khb.B1);
                    m30 m30Var4 = khbVar.G0;
                    jhb jhbVar4 = khbVar.A0;
                    m30Var4.c = jhbVar4;
                    m30Var4.a = false;
                    m30Var4.e = khbVar.z0;
                    m30Var4.f = khbVar.C0;
                    m30Var4.d = khbVar.D0;
                    m30Var4.b = null;
                    TLRPC.Document document2 = jhbVar4.document;
                    if (document2 != null) {
                        ef4.J.put(Long.valueOf(document2.id), 3);
                    } else {
                        ConcurrentHashMap concurrentHashMap = ef4.I;
                    }
                    ud4.H(khbVar.h).i(3, khbVar.A0.document, null, null, null, null);
                    if (j == 0) {
                        long j3 = khbVar.t1;
                        if (j3 != 0) {
                            khbVar.G0.a = true;
                            j2 = j3;
                            zd4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                            ((jhb) khbVar.G0.c).start(false, khbVar.A(), uri, j2, khb.D1, khb.B1);
                            khbVar.G0.m();
                        }
                    }
                    j2 = j;
                    zd4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                    ((jhb) khbVar.G0.c).start(false, khbVar.A(), uri, j2, khb.D1, khb.B1);
                    khbVar.G0.m();
                } else {
                    zd4.b("StoryViewer requestPlayer: url is null (1)");
                }
            }
            if (uri == null) {
                z = false;
            }
            i(false, z);
            khbVar.t1 = 0L;
            khbVar.U();
            return;
        }
        dd6 dd6Var2 = khbVar.E0;
        if (dd6Var2 != null) {
            dd6Var2.e(0L, null);
        }
        cd6 cd6Var2 = khbVar.B0;
        if (cd6Var2 != null) {
            if (cd6Var2.n) {
                cd6Var2.d();
            } else {
                cd6Var2.h();
            }
            khbVar.B0 = null;
        }
        zd4.b("StoryViewer requestPlayer ignored, because closed: " + khbVar.H0 + ", " + khbVar.V);
        m30Var.a = false;
        m30Var.c = null;
        m30Var.b = null;
    }

    public final void d(float f) {
        khb khbVar = this.d;
        if (khbVar.s0 != f) {
            khbVar.s0 = f;
            khbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        jhb jhbVar;
        khb khbVar = this.d;
        if (!khbVar.f1 && z && khbVar.l0) {
            khbVar.l0 = false;
            m30 m30Var = khbVar.G0;
            if (m30Var != null && (jhbVar = (jhb) m30Var.c) != null) {
                jhbVar.setSeeking(false);
            }
            ua8 w = khbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        khbVar.f1 = z;
        khbVar.U();
    }

    public final void g(boolean z) {
        khb khbVar = this.d;
        khbVar.X0 = z;
        khbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        int i;
        int i2;
        khb khbVar = this.d;
        dd6 dd6Var = khbVar.E0;
        int i3 = 8;
        if (dd6Var != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            dd6Var.setVisibility(i2);
        }
        SurfaceView surfaceView = khbVar.D0;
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
        chb chbVar = khbVar.C0;
        if (chbVar != null) {
            if (!z) {
                i3 = 0;
            }
            chbVar.setVisibility(i3);
        }
    }

    public final void j() {
        int indexOf;
        khb khbVar = this.d;
        tab tabVar = this.a;
        if (tabVar != null) {
            if (khbVar.o0.y0 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(khbVar.o0.y0);
            if (khbVar.o0.getCurrentPeerView() == null) {
                indexOf = -1;
            } else {
                indexOf = arrayList.indexOf(khbVar.o0.getCurrentPeerView().getCurrentDay());
            }
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
                if (!khbVar.o0.E(true)) {
                    khbVar.o(false);
                    return;
                }
                khbVar.o0.H0 = new mxa(this, tabVar, arrayList, (byte) 22);
                return;
            }
            khbVar.o(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.b);
        int indexOf2 = arrayList2.indexOf(Long.valueOf(khbVar.o0.getCurrentPeerView().getCurrentPeer()));
        if (indexOf2 >= 0) {
            arrayList2.remove(indexOf2);
            if (!khbVar.o0.E(true)) {
                khbVar.o(false);
                return;
            }
            khbVar.o0.H0 = new n79(this, arrayList2, indexOf2, (byte) 21);
            return;
        }
        khbVar.o(false);
    }
}
