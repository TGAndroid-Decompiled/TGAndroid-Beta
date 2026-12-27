package defpackage;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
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
public final class ryb implements fy2, ohe, Vector.TLDeserializer, i3b, ve, n8, eo9, bl6, zb6, d6b, do9, v0c, es9, ba5, nda, Continuation, frb, tz5, NativeLifecycleLock.NativeDisposer, s78, OnCompleteListener {
    public final byte a;
    public final Object b;

    public ryb(qs8 qs8Var, te4 te4Var) {
        this.a = (byte) 12;
        this.b = qs8Var;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        int i;
        int i2;
        View fragmentView;
        lw6 lw6Var = (lw6) ((soe) this.b);
        t26 J0 = an.J0(w9fVar, false);
        int i3 = J0.a;
        lw6Var.T = i3;
        int i4 = J0.c;
        lw6Var.U = i4;
        lw6Var.S = J0.d;
        boolean a = lw6Var.K.a();
        if (a) {
            i = an.M(44.0f);
        } else {
            i = 0;
        }
        lw6Var.K.setPadding(0, 0, 0, lw6Var.S);
        int M = an.M(72.0f) + lw6Var.S + i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lw6Var.O.getLayoutParams();
        if (marginLayoutParams.height != M) {
            marginLayoutParams.height = M;
            lw6Var.O.setLayoutParams(marginLayoutParams);
        }
        if (a) {
            i2 = lw6Var.S + i;
        } else {
            i2 = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) lw6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i2 || marginLayoutParams2.leftMargin != i3 || marginLayoutParams2.rightMargin != i4) {
            marginLayoutParams2.leftMargin = i3;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i2;
            lw6Var.c.setLayoutParams(marginLayoutParams2);
        }
        lw6Var.L.setPadding(i3, 0, i4, lw6Var.S);
        if (a) {
            w9fVar = w9fVar.a.m(0, 0, 0, lw6Var.S);
        }
        lw6Var.t0();
        lw6Var.r0();
        SparseArray sparseArray = lw6Var.a;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            qoe qoeVar = (qoe) sparseArray.valueAt(i5);
            if (qoeVar != null && (fragmentView = qoeVar.a.getFragmentView()) != null) {
                sne.b(fragmentView, w9fVar);
            }
        }
        return w9f.b;
    }

    @Override
    public final fv6 F() {
        return null;
    }

    @Override
    public final fv6 H() {
        return null;
    }

    @Override
    public final boolean J(int i) {
        return true;
    }

    @Override
    public final void a(String str) {
        l8e l8eVar = (l8e) this.b;
        l8eVar.Y1 = str;
        l8eVar.d2.O(true);
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((r06) obj2).c((i93) obj);
                return;
            default:
                ((f7e) obj2).a((qe4) obj);
                return;
        }
    }

    @Override
    public final void b() {
        ((nxd) this.b).e();
    }

    @Override
    public final int c() {
        return ord.u0(ord.U6, ((sge) this.b).K0);
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        iee ieeVar = (iee) this.b;
        lce G = ieeVar.V1.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                TL_stars.StarGift starGift = savedStarGift.gift;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    geb gebVar = new geb(ieeVar.getContext(), ieeVar.a, ieeVar.R1, ieeVar.K0, null);
                    gebVar.P2 = ieeVar.T1.b.contains(savedStarGift);
                    gebVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                    gebVar.show();
                }
            }
        }
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLRPC.PhotoSize lambda$readParams$0;
        TLRPC.PhotoSize lambda$readParams$02;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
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
    public final boolean e(int i, View view) {
        ((d1e) this.b).N.e(i, view);
        return true;
    }

    @Override
    public final Object f() {
        w9a w9aVar = (w9a) ((tc0) this.b).i;
        SQLiteDatabase a = w9aVar.a();
        a.beginTransaction();
        try {
            a.compileStatement("DELETE FROM log_event_dropped").execute();
            a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + w9aVar.b.t()).execute();
            a.setTransactionSuccessful();
            a.endTransaction();
            return null;
        } catch (Throwable th) {
            a.endTransaction();
            throw th;
        }
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return k3b.j(recyclerView);
    }

    @Override
    public final long get() {
        rle rleVar = ((mr8) this.b).a.J2;
        if (rleVar != null) {
            return rleVar.S();
        }
        return 0L;
    }

    @Override
    public final RecyclerView i(View view) {
        ((vib) this.b).getClass();
        return ((tib) view).a;
    }

    @Override
    public final void invoke(Object obj) {
        f5a f5aVar = (f5a) obj;
        ((c7e) ((qs8) this.b).b).p.getClass();
        f5aVar.a[0] = true;
        f5aVar.b.countDown();
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((dzb) obj3).i0((lce) obj);
                return;
            default:
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ((axd) obj3).i0((lce) obj, (View) obj2);
                return;
        }
    }

    @Override
    public final void k(int i) {
        bhe bheVar = (bhe) this.b;
        if (bheVar.h == null && !bheVar.f.e()) {
            bheVar.w.f.e(false, true);
        }
        bheVar.f();
    }

    @Override
    public final void m(int i) {
        qhe qheVar = ((lce) this.b).D;
        if (qheVar != null) {
            qheVar.a(Integer.valueOf(i));
        }
    }

    @Override
    public final void n(RecyclerView recyclerView) {
        de9.a(recyclerView);
    }

    @Override
    public final void o(df dfVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 5:
                ThemeActivity themeActivity = ((yrd) obj).a;
                if (an.S1()) {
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
                    nrd Q0 = ord.Q0("Blue");
                    nrd B0 = ord.B0();
                    SparseArray sparseArray = Q0.e0;
                    byte b2 = ord.n;
                    mrd mrdVar = (mrd) sparseArray.get(b2);
                    if (mrdVar != null) {
                        jrd jrdVar = new jrd();
                        jrdVar.c = "d";
                        jrdVar.a = "Blue_99_wp.jpg";
                        jrdVar.b = "Blue_99_wp.jpg";
                        mrdVar.y = jrdVar;
                        Q0.v(jrdVar);
                    }
                    if (Q0 != B0) {
                        Q0.u(b2);
                        ord.y1(Q0, true, false, true, false, false);
                        themeActivity.c.K1(Q0, null);
                        themeActivity.c.E0(0);
                        return;
                    } else if (Q0.c0 != b2) {
                        if (themeActivity.f == 1) {
                            z = true;
                        }
                        ord.K1(B0, z, b2, null);
                        themeActivity.a.g(themeActivity.y0);
                        return;
                    } else {
                        ord.t1(true);
                        return;
                    }
                }
                return;
            case 6:
                jud judVar = ((ntd) obj).a;
                nrd nrdVar = judVar.j0;
                ord.i0(nrdVar, judVar.w, true);
                ord.o();
                ord.s1(false, false);
                e38.e().k(280, nrdVar, Boolean.valueOf(judVar.k0), null, -1);
                judVar.finishFragment();
                return;
            default:
                ((wbe) obj).a.M0(true);
                return;
        }
    }

    @Override
    public final void onComplete(Task task) {
        qpf.b((Intent) this.b);
    }

    @Override
    public final void r(long j, te8 te8Var) {
        m3g.b(j, te8Var, ((rha) this.b).c);
    }

    @Override
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        lme lmeVar;
        int i;
        int i2;
        double d;
        double d2;
        int i3;
        int i4;
        int ceil;
        double ceil2;
        mme mmeVar = (mme) this.b;
        ImageReceiver imageReceiver2 = mmeVar.U;
        if (z) {
            if (mmeVar.R != null || mmeVar.h0 != null) {
                int M = an.M(150.0f);
                ht8 ht8Var = mmeVar.R;
                if (ht8Var != null) {
                    ArrayList arrayList = ht8Var.w;
                    int indexOf = arrayList.indexOf(ht8Var.b((int) mmeVar.S));
                    if (indexOf != -1) {
                        if (indexOf == arrayList.size() - 1) {
                            int videoDuration = ht8Var.getVideoDuration() / 1000;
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
                    ht8 ht8Var2 = mmeVar.R;
                    int i5 = (int) mmeVar.S;
                    int videoDuration2 = ht8Var2.getVideoDuration() / 1000;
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
                    mmeVar.V = (int) ((min % 5) * p);
                    mmeVar.W = (int) ((min / 5) * n);
                    i = (int) p;
                    mmeVar.a0 = i;
                    i2 = (int) n;
                    mmeVar.b0 = i2;
                } else {
                    z4 = true;
                    int i6 = 0;
                    while (true) {
                        if (i6 < mmeVar.h0.size()) {
                            lmeVar = (lme) mmeVar.h0.get(i6);
                            if (i6 == 0) {
                                d = 0.0d;
                            } else {
                                d = lmeVar.a;
                            }
                            if (i6 == mmeVar.h0.size() - 1) {
                                d2 = 9.9999999E7d;
                            } else {
                                d2 = ((lme) mmeVar.h0.get(i6 + 1)).a;
                            }
                            double d3 = mmeVar.S;
                            if (d3 >= d && d3 <= d2) {
                                break;
                            }
                            i6++;
                        } else {
                            lmeVar = null;
                            break;
                        }
                    }
                    if (lmeVar != null) {
                        mmeVar.V = lmeVar.b;
                        mmeVar.W = lmeVar.c;
                        i = mmeVar.f0;
                        mmeVar.a0 = i;
                        i2 = mmeVar.g0;
                        mmeVar.b0 = i2;
                    } else {
                        return;
                    }
                }
                mmeVar.T = z4;
                float f = i / i2;
                if (f > 1.0f) {
                    i3 = (int) (M / f);
                } else {
                    M = (int) (M * f);
                    i3 = M;
                }
                ViewGroup.LayoutParams layoutParams = mmeVar.getLayoutParams();
                if (mmeVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                    layoutParams.width = M;
                    layoutParams.height = i3;
                    mmeVar.setVisibility(0);
                    mmeVar.requestLayout();
                }
            }
        }
    }

    public ryb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void p() {
    }

    @Override
    public final void L(ArrayList arrayList) {
    }

    @Override
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override
    public final void N(int i, Drawable drawable) {
    }

    @Override
    public final void q(View view, float f, float f2) {
    }
}
