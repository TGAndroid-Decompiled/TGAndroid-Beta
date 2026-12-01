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
public final class ehb implements sa8 {
    public final wab a;
    public final ArrayList b;
    public final Context c;
    public final nhb d;

    public ehb(nhb nhbVar, wab wabVar, ArrayList arrayList, Context context) {
        this.d = nhbVar;
        this.a = wabVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        nhb nhbVar = this.d;
        if (nhbVar.K == i && nhbVar.J == j) {
            return;
        }
        nhbVar.J = j;
        nhbVar.K = i;
    }

    public final void b(boolean z) {
        int i;
        nhb nhbVar = this.d;
        e eVar = nhbVar.f;
        if (nhbVar.b) {
            if (!nhbVar.c) {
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
        WindowManager.LayoutParams layoutParams = nhbVar.r;
        if (z) {
            i = 48;
        } else {
            i = 16;
        }
        layoutParams.softInputMode = i;
        try {
            nhbVar.n.updateViewLayout(nhbVar.s, layoutParams);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, m30 m30Var) {
        String uri2;
        String uri3;
        long j2;
        mhb mhbVar;
        nhb nhbVar = this.d;
        ArrayList arrayList = nhbVar.M0;
        if (!nhbVar.H0 && nhbVar.V >= 0.9f) {
            Uri uri4 = nhbVar.F0;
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
            if (equals && (mhbVar = nhbVar.A0) != null) {
                if (equals) {
                    nhbVar.G0 = m30Var;
                    m30Var.c = mhbVar;
                    m30Var.b = null;
                    mhbVar.setSpeed(nhb.B1);
                    m30 m30Var2 = nhbVar.G0;
                    m30Var2.a = nhbVar.A0.firstFrameRendered;
                    m30Var2.e = nhbVar.z0;
                    m30Var2.f = nhbVar.C0;
                    m30Var2.d = nhbVar.D0;
                    ae4.b("StoryViewer requestPlayer: same url");
                }
            } else {
                nhbVar.F0 = uri;
                ed6 ed6Var = nhbVar.E0;
                if (ed6Var != null) {
                    ed6Var.e(0L, null);
                }
                dd6 dd6Var = nhbVar.B0;
                if (dd6Var != null) {
                    if (dd6Var.n) {
                        dd6Var.d();
                    } else {
                        dd6Var.h();
                    }
                    nhbVar.B0 = null;
                }
                mhb mhbVar2 = nhbVar.A0;
                if (mhbVar2 != null) {
                    mhbVar2.release(null);
                    nhbVar.A0 = null;
                }
                m30 m30Var3 = nhbVar.G0;
                if (m30Var3 != null) {
                    m30Var3.c = null;
                    m30Var3.b = null;
                    m30Var3.a = false;
                    m30Var3.e = null;
                    m30Var3.f = null;
                    m30Var3.d = null;
                    m30Var3.m();
                    nhbVar.G0 = null;
                }
                if (uri != null) {
                    nhbVar.G0 = m30Var;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        } else if (((mhb) arrayList.get(i)).uri.equals(uri)) {
                            nhbVar.A0 = (mhb) arrayList.remove(i);
                            break;
                        } else {
                            i++;
                        }
                    }
                    mhb mhbVar3 = nhbVar.A0;
                    if (mhbVar3 == null) {
                        mhbVar3 = new mhb(nhbVar, nhbVar.D0, nhbVar.C0);
                        nhbVar.A0 = mhbVar3;
                        mhbVar3.document = document;
                    }
                    mhbVar3.uri = uri;
                    mhbVar3.setSpeed(nhb.B1);
                    m30 m30Var4 = nhbVar.G0;
                    mhb mhbVar4 = nhbVar.A0;
                    m30Var4.c = mhbVar4;
                    m30Var4.a = false;
                    m30Var4.e = nhbVar.z0;
                    m30Var4.f = nhbVar.C0;
                    m30Var4.d = nhbVar.D0;
                    m30Var4.b = null;
                    TLRPC.Document document2 = mhbVar4.document;
                    if (document2 != null) {
                        ff4.J.put(Long.valueOf(document2.id), 3);
                    } else {
                        ConcurrentHashMap concurrentHashMap = ff4.I;
                    }
                    vd4.H(nhbVar.h).i(3, nhbVar.A0.document, null, null, null, null);
                    if (j == 0) {
                        long j3 = nhbVar.t1;
                        if (j3 != 0) {
                            nhbVar.G0.a = true;
                            j2 = j3;
                            ae4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                            ((mhb) nhbVar.G0.c).start(false, nhbVar.A(), uri, j2, nhb.D1, nhb.B1);
                            nhbVar.G0.m();
                        }
                    }
                    j2 = j;
                    ae4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                    ((mhb) nhbVar.G0.c).start(false, nhbVar.A(), uri, j2, nhb.D1, nhb.B1);
                    nhbVar.G0.m();
                } else {
                    ae4.b("StoryViewer requestPlayer: url is null (1)");
                }
            }
            if (uri == null) {
                z = false;
            }
            i(false, z);
            nhbVar.t1 = 0L;
            nhbVar.U();
            return;
        }
        ed6 ed6Var2 = nhbVar.E0;
        if (ed6Var2 != null) {
            ed6Var2.e(0L, null);
        }
        dd6 dd6Var2 = nhbVar.B0;
        if (dd6Var2 != null) {
            if (dd6Var2.n) {
                dd6Var2.d();
            } else {
                dd6Var2.h();
            }
            nhbVar.B0 = null;
        }
        ae4.b("StoryViewer requestPlayer ignored, because closed: " + nhbVar.H0 + ", " + nhbVar.V);
        m30Var.a = false;
        m30Var.c = null;
        m30Var.b = null;
    }

    public final void d(float f) {
        nhb nhbVar = this.d;
        if (nhbVar.s0 != f) {
            nhbVar.s0 = f;
            nhbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        mhb mhbVar;
        nhb nhbVar = this.d;
        if (!nhbVar.f1 && z && nhbVar.l0) {
            nhbVar.l0 = false;
            m30 m30Var = nhbVar.G0;
            if (m30Var != null && (mhbVar = (mhb) m30Var.c) != null) {
                mhbVar.setSeeking(false);
            }
            xa8 w = nhbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        nhbVar.f1 = z;
        nhbVar.U();
    }

    public final void g(boolean z) {
        nhb nhbVar = this.d;
        nhbVar.X0 = z;
        nhbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        int i;
        int i2;
        nhb nhbVar = this.d;
        ed6 ed6Var = nhbVar.E0;
        int i3 = 8;
        if (ed6Var != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            ed6Var.setVisibility(i2);
        }
        SurfaceView surfaceView = nhbVar.D0;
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
        fhb fhbVar = nhbVar.C0;
        if (fhbVar != null) {
            if (!z) {
                i3 = 0;
            }
            fhbVar.setVisibility(i3);
        }
    }

    public final void j() {
        int indexOf;
        nhb nhbVar = this.d;
        wab wabVar = this.a;
        if (wabVar != null) {
            if (nhbVar.o0.y0 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(nhbVar.o0.y0);
            if (nhbVar.o0.getCurrentPeerView() == null) {
                indexOf = -1;
            } else {
                indexOf = arrayList.indexOf(nhbVar.o0.getCurrentPeerView().getCurrentDay());
            }
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
                if (!nhbVar.o0.E(true)) {
                    nhbVar.o(false);
                    return;
                }
                nhbVar.o0.H0 = new pxa(this, wabVar, arrayList, (byte) 22);
                return;
            }
            nhbVar.o(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.b);
        int indexOf2 = arrayList2.indexOf(Long.valueOf(nhbVar.o0.getCurrentPeerView().getCurrentPeer()));
        if (indexOf2 >= 0) {
            arrayList2.remove(indexOf2);
            if (!nhbVar.o0.E(true)) {
                nhbVar.o(false);
                return;
            }
            nhbVar.o0.H0 = new q79(this, arrayList2, indexOf2, (byte) 21);
            return;
        }
        nhbVar.o(false);
    }
}
