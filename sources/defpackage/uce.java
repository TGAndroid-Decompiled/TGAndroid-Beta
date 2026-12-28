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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ThemeActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.VideoTrack;
public final class uce implements Vector.TLDeserializer, ksa, re, b8f, l8, af9, we6, nv2, b66, bva, ze9, xob, zi9, z55, u3a, Continuation, vfb, du5, NativeLifecycleLock.NativeDisposer, c08, OnCompleteListener, nof {
    public final byte a;
    public final Object b;

    public uce(ph8 ph8Var, eb4 eb4Var) {
        this.a = (byte) 10;
        this.b = ph8Var;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        xcf xcfVar;
        int i;
        int i2;
        double d;
        double d2;
        int i3;
        int i4;
        int ceil;
        double ceil2;
        ycf ycfVar = (ycf) this.b;
        ImageReceiver imageReceiver2 = ycfVar.U;
        if (z) {
            if (ycfVar.R != null || ycfVar.h0 != null) {
                int M = nm.M(150.0f);
                xk8 xk8Var = ycfVar.R;
                if (xk8Var != null) {
                    ArrayList arrayList = xk8Var.w;
                    int indexOf = arrayList.indexOf(xk8Var.b((int) ycfVar.S));
                    if (indexOf != -1) {
                        if (indexOf == arrayList.size() - 1) {
                            int videoDuration = xk8Var.getVideoDuration() / 1000;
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
                    xk8 xk8Var2 = ycfVar.R;
                    int i5 = (int) ycfVar.S;
                    int videoDuration2 = xk8Var2.getVideoDuration() / 1000;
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
                    ycfVar.V = (int) ((min % 5) * p);
                    ycfVar.W = (int) ((min / 5) * n);
                    i = (int) p;
                    ycfVar.a0 = i;
                    i2 = (int) n;
                    ycfVar.b0 = i2;
                } else {
                    z4 = true;
                    int i6 = 0;
                    while (true) {
                        if (i6 < ycfVar.h0.size()) {
                            xcfVar = (xcf) ycfVar.h0.get(i6);
                            if (i6 == 0) {
                                d = 0.0d;
                            } else {
                                d = xcfVar.a;
                            }
                            if (i6 == ycfVar.h0.size() - 1) {
                                d2 = 9.9999999E7d;
                            } else {
                                d2 = ((xcf) ycfVar.h0.get(i6 + 1)).a;
                            }
                            double d3 = ycfVar.S;
                            if (d3 >= d && d3 <= d2) {
                                break;
                            }
                            i6++;
                        } else {
                            xcfVar = null;
                            break;
                        }
                    }
                    if (xcfVar != null) {
                        ycfVar.V = xcfVar.b;
                        ycfVar.W = xcfVar.c;
                        i = ycfVar.f0;
                        ycfVar.a0 = i;
                        i2 = ycfVar.g0;
                        ycfVar.b0 = i2;
                    } else {
                        return;
                    }
                }
                ycfVar.T = z4;
                float f = i / i2;
                if (f > 1.0f) {
                    i3 = (int) (M / f);
                } else {
                    M = (int) (M * f);
                    i3 = M;
                }
                ViewGroup.LayoutParams layoutParams = ycfVar.getLayoutParams();
                if (ycfVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                    layoutParams.width = M;
                    layoutParams.height = i3;
                    ycfVar.setVisibility(0);
                    ycfVar.requestLayout();
                }
            }
        }
    }

    @Override
    public final xo6 L0() {
        return null;
    }

    @Override
    public final void a(String str) {
        ize izeVar = (ize) this.b;
        izeVar.Y1 = str;
        izeVar.d2.O(true);
    }

    @Override
    public final void accept(Object obj) {
        ((hye) this.b).a((bb4) obj);
    }

    @Override
    public final void b(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 28:
                ((oof) obj).M.setShadowLayer(f * 2.0f, f2, -0.0f, ro2.p(i, Math.round(Color.alpha(i) * 0.5f)));
                return;
            default:
                ((uo) obj).s(f, f2, i);
                return;
        }
    }

    @Override
    public final void d() {
        ((ooe) this.b).e();
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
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
    public final void e(float f, float f2, int i, View view) {
        a5f a5fVar = (a5f) this.b;
        d3f G = a5fVar.V1.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof dmc) {
                dmc dmcVar = (dmc) obj;
                TL_stars.StarGift starGift = dmcVar.gift;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    c3b c3bVar = new c3b(a5fVar.getContext(), a5fVar.a, a5fVar.R1, a5fVar.K0, null);
                    c3bVar.P2 = a5fVar.T1.b.contains(dmcVar);
                    c3bVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                    c3bVar.show();
                }
            }
        }
    }

    @Override
    public final boolean f(int i, View view) {
        ((dse) this.b).N.f(i, view);
        return true;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return msa.j(recyclerView);
    }

    @Override
    public final long get() {
        ccf ccfVar = ((dj8) this.b).a.J2;
        if (ccfVar != null) {
            return ccfVar.S();
        }
        return 0L;
    }

    @Override
    public final Object h() {
        h0a h0aVar = (h0a) ((dc0) this.b).i;
        SQLiteDatabase a = h0aVar.a();
        a.beginTransaction();
        try {
            a.compileStatement("DELETE FROM log_event_dropped").execute();
            a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + h0aVar.b.f()).execute();
            a.setTransactionSuccessful();
            a.endTransaction();
            return null;
        } catch (Throwable th) {
            a.endTransaction();
            throw th;
        }
    }

    @Override
    public final RecyclerView i(View view) {
        ((r7b) this.b).getClass();
        return ((p7b) view).a;
    }

    @Override
    public final void invoke(Object obj) {
        xv9 xv9Var = (xv9) obj;
        ((eye) ((ph8) this.b).b).p.getClass();
        xv9Var.a[0] = true;
        xv9Var.b.countDown();
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        ((boe) this.b).i0((d3f) obj, (View) obj2);
    }

    @Override
    public final int k() {
        return aje.u0(aje.U6, ((e7f) this.b).K0);
    }

    @Override
    public final boolean l1(int i) {
        return true;
    }

    @Override
    public final void m(int i) {
        d8f d8fVar = ((d3f) this.b).D;
        if (d8fVar != null) {
            d8fVar.a(Integer.valueOf(i));
        }
    }

    @Override
    public final void n(RecyclerView recyclerView) {
        g59.a(recyclerView);
    }

    @Override
    public final void onComplete(Task task) {
        xfg.b((Intent) this.b);
    }

    @Override
    public final void q(int i) {
        o7f o7fVar = (o7f) this.b;
        if (o7fVar.h == null && !o7fVar.f.e()) {
            o7fVar.w.f.e(false, true);
        }
        o7fVar.f();
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        int i;
        int i2;
        View fragmentView;
        dq6 dq6Var = (dq6) ((gff) this.b);
        dx5 J0 = nm.J0(g0gVar, false);
        int i3 = J0.a;
        dq6Var.T = i3;
        int i4 = J0.c;
        dq6Var.U = i4;
        dq6Var.S = J0.d;
        boolean a = dq6Var.K.a();
        if (a) {
            i = nm.M(44.0f);
        } else {
            i = 0;
        }
        dq6Var.K.setPadding(0, 0, 0, dq6Var.S);
        int M = nm.M(72.0f) + dq6Var.S + i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dq6Var.O.getLayoutParams();
        if (marginLayoutParams.height != M) {
            marginLayoutParams.height = M;
            dq6Var.O.setLayoutParams(marginLayoutParams);
        }
        if (a) {
            i2 = dq6Var.S + i;
        } else {
            i2 = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) dq6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i2 || marginLayoutParams2.leftMargin != i3 || marginLayoutParams2.rightMargin != i4) {
            marginLayoutParams2.leftMargin = i3;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i2;
            dq6Var.c.setLayoutParams(marginLayoutParams2);
        }
        dq6Var.L.setPadding(i3, 0, i4, dq6Var.S);
        if (a) {
            g0gVar = g0gVar.a.m(0, 0, 0, dq6Var.S);
        }
        dq6Var.t0();
        dq6Var.r0();
        SparseArray sparseArray = dq6Var.a;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            eff effVar = (eff) sparseArray.valueAt(i5);
            if (effVar != null && (fragmentView = effVar.a.getFragmentView()) != null) {
                fef.b(fragmentView, g0gVar);
            }
        }
        return g0g.b;
    }

    @Override
    public final xo6 r0() {
        return null;
    }

    @Override
    public final void s(long j, z68 z68Var) {
        lug.b(j, z68Var, ((w7a) this.b).c);
    }

    @Override
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override
    public final void u(ze zeVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 3:
                ThemeActivity themeActivity = ((kje) obj).a;
                if (nm.S1()) {
                    i2 = 18;
                } else {
                    i2 = 16;
                }
                boolean M0 = themeActivity.M0(i2);
                if (themeActivity.L0(17, true)) {
                    M0 = true;
                }
                if (M0) {
                    themeActivity.a.h(ThemeActivity.u0(themeActivity), new Object());
                    themeActivity.a.h(ThemeActivity.k0(themeActivity), new Object());
                }
                if (themeActivity.c != null) {
                    zie Q0 = aje.Q0("Blue");
                    zie B0 = aje.B0();
                    SparseArray sparseArray = Q0.e0;
                    byte b2 = aje.n;
                    yie yieVar = (yie) sparseArray.get(b2);
                    if (yieVar != null) {
                        vie vieVar = new vie();
                        vieVar.c = "d";
                        vieVar.a = "Blue_99_wp.jpg";
                        vieVar.b = "Blue_99_wp.jpg";
                        yieVar.y = vieVar;
                        Q0.v(vieVar);
                    }
                    if (Q0 != B0) {
                        Q0.u(b2);
                        aje.y1(Q0, true, false, true, false, false);
                        themeActivity.c.K1(Q0, null);
                        themeActivity.c.E0(0);
                        return;
                    } else if (Q0.c0 != b2) {
                        if (themeActivity.f == 1) {
                            z = true;
                        }
                        aje.K1(B0, z, b2, null);
                        themeActivity.a.g(themeActivity.y0);
                        return;
                    } else {
                        aje.t1(true);
                        return;
                    }
                }
                return;
            case 4:
                ple pleVar = ((yke) obj).a;
                zie zieVar = pleVar.j0;
                aje.i0(zieVar, pleVar.w, true);
                aje.o();
                aje.s1(false, false);
                yv7.e().k(280, zieVar, Boolean.valueOf(pleVar.k0), null, -1);
                pleVar.finishFragment();
                return;
            default:
                ((q2f) ((uv8) obj).b).M0(true);
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    public uce(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void o() {
    }

    @Override
    public final void F1(ArrayList arrayList) {
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
