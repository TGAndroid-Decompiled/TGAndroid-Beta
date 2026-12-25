package defpackage;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ThemeActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.VideoTrack;
public final class p0c implements Vector.TLDeserializer, q2b, we, axc, n8, kn9, fl6, ly2, ec6, l5b, jn9, vzb, kr9, fa5, vca, Continuation, nqb, xz5, NativeLifecycleLock.NativeDisposer, a78, OnCompleteListener, jdd {
    public final byte a;
    public final Object b;

    public p0c(r29 r29Var, ye4 ye4Var) {
        this.a = (byte) 10;
        this.b = r29Var;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final jv6 G0() {
        return null;
    }

    @Override
    public final void a(String str) {
        ync yncVar = (ync) this.b;
        yncVar.Y1 = str;
        yncVar.d2.O(true);
    }

    @Override
    public final void accept(Object obj) {
        ((tmc) this.b).a((ve4) obj);
    }

    @Override
    public final void b() {
        ((adc) this.b).e();
    }

    @Override
    public final void c(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 28:
                ((kdd) obj).M.setShadowLayer(f * 2.0f, f2, -0.0f, mr2.p(i, Math.round(Color.alpha(i) * 0.5f)));
                return;
            default:
                ((jp) obj).s(f, f2, i);
                return;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        ((qgc) this.b).N.d(i, view);
        return true;
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLRPC.PhotoSize lambda$readParams$0;
        TLRPC.PhotoSize lambda$readParams$02;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lambda$readParams$0 = ((TLRPC.TL_stickerSet) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$0;
            default:
                lambda$readParams$02 = ((TLRPC.TL_stickerSet_layer143) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$02;
        }
    }

    @Override
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        vtc vtcVar = (vtc) this.b;
        yrc G = vtcVar.V1.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                TL_stars.StarGift starGift = savedStarGift.gift;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    ndb ndbVar = new ndb(vtcVar.getContext(), vtcVar.a, vtcVar.R1, vtcVar.K0, null);
                    ndbVar.P2 = vtcVar.T1.b.contains(savedStarGift);
                    ndbVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                    ndbVar.show();
                }
            }
        }
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return s2b.j(recyclerView);
    }

    @Override
    public final long mo26get() {
        a1d a1dVar = ((rq8) this.b).a.J2;
        if (a1dVar != null) {
            return a1dVar.S();
        }
        return 0L;
    }

    @Override
    public final RecyclerView h(View view) {
        ((dib) this.b).getClass();
        return ((bib) view).a;
    }

    @Override
    public final boolean h1(int i) {
        return true;
    }

    @Override
    public final int i() {
        return d7c.u0(d7c.U6, ((ewc) this.b).K0);
    }

    @Override
    public final void invoke(Object obj) {
        m4a m4aVar = (m4a) obj;
        ((qmc) ((r29) this.b).b).p.getClass();
        m4aVar.a[0] = true;
        m4aVar.b.countDown();
    }

    @Override
    public final void j(int i) {
        cxc cxcVar = ((yrc) this.b).D;
        if (cxcVar != null) {
            cxcVar.a(Integer.valueOf(i));
        }
    }

    @Override
    public final void k(long j, yd8 yd8Var) {
        xie.b(j, yd8Var, ((yga) this.b).c);
    }

    @Override
    public final void l(int i) {
        nwc nwcVar = (nwc) this.b;
        if (nwcVar.h == null && !nwcVar.f.e()) {
            nwcVar.w.f.e(false, true);
        }
        nwcVar.f();
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        ((lcc) this.b).h0((yrc) obj, (View) obj2);
    }

    @Override
    public final Object n() {
        d9a d9aVar = (d9a) ((vc0) this.b).i;
        SQLiteDatabase a = d9aVar.a();
        a.beginTransaction();
        try {
            a.compileStatement("DELETE FROM log_event_dropped").execute();
            a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + d9aVar.b.u()).execute();
            a.setTransactionSuccessful();
            a.endTransaction();
            return null;
        } catch (Throwable th) {
            a.endTransaction();
            throw th;
        }
    }

    @Override
    public final void onComplete(Task task) {
        a5e.b((Intent) this.b);
    }

    @Override
    public final void p(RecyclerView recyclerView) {
        hd9.a(recyclerView);
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        u1d u1dVar;
        int i;
        int i2;
        double d;
        double d2;
        int i3;
        int i4;
        int ceil;
        double ceil2;
        v1d v1dVar = (v1d) this.b;
        ImageReceiver imageReceiver2 = v1dVar.U;
        if (z) {
            if (v1dVar.R != null || v1dVar.h0 != null) {
                int M = cn.M(150.0f);
                ls8 ls8Var = v1dVar.R;
                if (ls8Var != null) {
                    ArrayList arrayList = ls8Var.w;
                    int indexOf = arrayList.indexOf(ls8Var.b((int) v1dVar.S));
                    if (indexOf != -1) {
                        if (indexOf == arrayList.size() - 1) {
                            int videoDuration = ls8Var.getVideoDuration() / 1000;
                            z4 = true;
                            if (videoDuration <= 100) {
                                ceil2 = Math.ceil(videoDuration);
                            } else if (videoDuration <= 250) {
                                ceil2 = Math.ceil(videoDuration / 2.0f);
                            } else if (videoDuration <= 500) {
                                ceil2 = Math.ceil(videoDuration / 4.0f);
                            } else if (videoDuration <= 1000) {
                                ceil2 = Math.ceil(videoDuration / 5.0f);
                            } else {
                                ceil2 = Math.ceil(videoDuration / 10.0f);
                            }
                            i4 = Math.min(25, (((int) ceil2) - ((arrayList.size() - 1) * 25)) + 1);
                        } else {
                            z4 = true;
                            i4 = 25;
                        }
                    } else {
                        z4 = true;
                        i4 = 0;
                    }
                    float p = imageReceiver2.p() / Math.min(i4, 5);
                    float n = imageReceiver2.n() / ((int) Math.ceil(i4 / 5.0f));
                    ls8 ls8Var2 = v1dVar.R;
                    int i5 = (int) v1dVar.S;
                    int videoDuration2 = ls8Var2.getVideoDuration() / 1000;
                    if (videoDuration2 <= 100) {
                        ceil = ((int) Math.ceil(i5)) % 25;
                    } else if (videoDuration2 <= 250) {
                        ceil = ((int) Math.ceil(i5 / 2.0f)) % 25;
                    } else if (videoDuration2 <= 500) {
                        ceil = ((int) Math.ceil(i5 / 4.0f)) % 25;
                    } else if (videoDuration2 <= 1000) {
                        ceil = ((int) Math.ceil(i5 / 5.0f)) % 25;
                    } else {
                        ceil = ((int) Math.ceil(i5 / 10.0f)) % 25;
                    }
                    int min = Math.min(ceil, i4 - 1);
                    v1dVar.V = (int) ((min % 5) * p);
                    v1dVar.W = (int) ((min / 5) * n);
                    i = (int) p;
                    v1dVar.a0 = i;
                    i2 = (int) n;
                    v1dVar.b0 = i2;
                } else {
                    z4 = true;
                    int i6 = 0;
                    while (true) {
                        if (i6 < v1dVar.h0.size()) {
                            u1dVar = (u1d) v1dVar.h0.get(i6);
                            if (i6 == 0) {
                                d = 0.0d;
                            } else {
                                d = u1dVar.a;
                            }
                            if (i6 == v1dVar.h0.size() - 1) {
                                d2 = 9.9999999E7d;
                            } else {
                                d2 = ((u1d) v1dVar.h0.get(i6 + 1)).a;
                            }
                            double d3 = v1dVar.S;
                            if (d3 >= d && d3 <= d2) {
                                break;
                            }
                            i6++;
                        } else {
                            u1dVar = null;
                            break;
                        }
                    }
                    if (u1dVar != null) {
                        v1dVar.V = u1dVar.b;
                        v1dVar.W = u1dVar.c;
                        i = v1dVar.f0;
                        v1dVar.a0 = i;
                        i2 = v1dVar.g0;
                        v1dVar.b0 = i2;
                    } else {
                        return;
                    }
                }
                v1dVar.T = z4;
                float f = i / i2;
                if (f > 1.0f) {
                    i3 = (int) (M / f);
                } else {
                    M = (int) (M * f);
                    i3 = M;
                }
                ViewGroup.LayoutParams layoutParams = v1dVar.getLayoutParams();
                if (v1dVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                    layoutParams.width = M;
                    layoutParams.height = i3;
                    v1dVar.setVisibility(0);
                    v1dVar.requestLayout();
                }
            }
        }
    }

    @Override
    public final jv6 t0() {
        return null;
    }

    @Override
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override
    public final void y(ef efVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 3:
                ThemeActivity themeActivity = ((n7c) obj).a;
                if (cn.S1()) {
                    i2 = 18;
                } else {
                    i2 = 16;
                }
                boolean M0 = themeActivity.M0(i2);
                if (themeActivity.L0(17, true)) {
                    M0 = true;
                }
                if (M0) {
                    themeActivity.a.h(ThemeActivity.t0(themeActivity), new Object());
                    themeActivity.a.h(ThemeActivity.j0(themeActivity), new Object());
                }
                if (themeActivity.c != null) {
                    c7c Q0 = d7c.Q0("Blue");
                    c7c B0 = d7c.B0();
                    SparseArray sparseArray = Q0.e0;
                    byte b2 = d7c.n;
                    b7c b7cVar = (b7c) sparseArray.get(b2);
                    if (b7cVar != null) {
                        y6c y6cVar = new y6c();
                        y6cVar.c = "d";
                        y6cVar.a = "Blue_99_wp.jpg";
                        y6cVar.b = "Blue_99_wp.jpg";
                        b7cVar.y = y6cVar;
                        Q0.v(y6cVar);
                    }
                    if (Q0 != B0) {
                        Q0.u(b2);
                        d7c.y1(Q0, true, false, true, false, false);
                        themeActivity.c.K1(Q0, null);
                        themeActivity.c.E0(0);
                        return;
                    } else if (Q0.c0 != b2) {
                        if (themeActivity.f == 1) {
                            z = true;
                        }
                        d7c.K1(B0, z, b2, null);
                        themeActivity.a.g(themeActivity.y0);
                        return;
                    } else {
                        d7c.t1(true);
                        return;
                    }
                }
                return;
            case 4:
                y9c y9cVar = ((c9c) obj).a;
                c7c c7cVar = y9cVar.j0;
                d7c.i0(c7cVar, y9cVar.w, true);
                d7c.o();
                d7c.s1(false, false);
                v28.e().k(280, c7cVar, Boolean.valueOf(y9cVar.k0), null, -1);
                y9cVar.finishFragment();
                return;
            default:
                ((jrc) obj).a.M0(true);
                return;
        }
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        int i;
        int i2;
        View fragmentView;
        pw6 pw6Var = (pw6) ((b4d) this.b);
        x26 J0 = cn.J0(ipdVar, false);
        int i3 = J0.a;
        pw6Var.T = i3;
        int i4 = J0.c;
        pw6Var.U = i4;
        pw6Var.S = J0.d;
        boolean a = pw6Var.K.a();
        if (a) {
            i = cn.M(44.0f);
        } else {
            i = 0;
        }
        pw6Var.K.setPadding(0, 0, 0, pw6Var.S);
        int M = cn.M(72.0f) + pw6Var.S + i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pw6Var.O.getLayoutParams();
        if (marginLayoutParams.height != M) {
            marginLayoutParams.height = M;
            pw6Var.O.setLayoutParams(marginLayoutParams);
        }
        if (a) {
            i2 = pw6Var.S + i;
        } else {
            i2 = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) pw6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i2 || marginLayoutParams2.leftMargin != i3 || marginLayoutParams2.rightMargin != i4) {
            marginLayoutParams2.leftMargin = i3;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i2;
            pw6Var.c.setLayoutParams(marginLayoutParams2);
        }
        pw6Var.L.setPadding(i3, 0, i4, pw6Var.S);
        if (a) {
            ipdVar = ipdVar.a.m(0, 0, 0, pw6Var.S);
        }
        pw6Var.s0();
        pw6Var.q0();
        SparseArray sparseArray = pw6Var.a;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            z3d z3dVar = (z3d) sparseArray.valueAt(i5);
            if (z3dVar != null && (fragmentView = z3dVar.a.getFragmentView()) != null) {
                b3d.b(fragmentView, ipdVar);
            }
        }
        return ipd.b;
    }

    public p0c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void o() {
    }

    @Override
    public final void k1(ArrayList arrayList) {
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
