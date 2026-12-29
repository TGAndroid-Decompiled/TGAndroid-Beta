package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.Continuation;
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
public final class tlb implements t18, ov2, sbf, Vector.TLDeserializer, dua, re, l8, sg9, af6, nv7, d66, s25, wwa, rg9, frb, rk9, a65, p5a, Continuation, phb, fu5 {
    public final byte a;
    public final Object b;

    public tlb(hj8 hj8Var, fb4 fb4Var) {
        this.a = (byte) 13;
        this.b = hj8Var;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        tgf tgfVar;
        int i;
        int i2;
        double d;
        double d2;
        int i3;
        int i4;
        int ceil;
        double ceil2;
        ugf ugfVar = (ugf) this.b;
        ImageReceiver imageReceiver2 = ugfVar.U;
        if (z) {
            if (ugfVar.R != null || ugfVar.h0 != null) {
                int M = nm.M(150.0f);
                pm8 pm8Var = ugfVar.R;
                if (pm8Var != null) {
                    ArrayList arrayList = pm8Var.w;
                    int indexOf = arrayList.indexOf(pm8Var.b((int) ugfVar.S));
                    if (indexOf != -1) {
                        if (indexOf == arrayList.size() - 1) {
                            int videoDuration = pm8Var.getVideoDuration() / 1000;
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
                    pm8 pm8Var2 = ugfVar.R;
                    int i5 = (int) ugfVar.S;
                    int videoDuration2 = pm8Var2.getVideoDuration() / 1000;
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
                    ugfVar.V = (int) ((min % 5) * p);
                    ugfVar.W = (int) ((min / 5) * n);
                    i = (int) p;
                    ugfVar.a0 = i;
                    i2 = (int) n;
                    ugfVar.b0 = i2;
                } else {
                    z4 = true;
                    int i6 = 0;
                    while (true) {
                        if (i6 < ugfVar.h0.size()) {
                            tgfVar = (tgf) ugfVar.h0.get(i6);
                            if (i6 == 0) {
                                d = 0.0d;
                            } else {
                                d = tgfVar.a;
                            }
                            if (i6 == ugfVar.h0.size() - 1) {
                                d2 = 9.9999999E7d;
                            } else {
                                d2 = ((tgf) ugfVar.h0.get(i6 + 1)).a;
                            }
                            double d3 = ugfVar.S;
                            if (d3 >= d && d3 <= d2) {
                                break;
                            }
                            i6++;
                        } else {
                            tgfVar = null;
                            break;
                        }
                    }
                    if (tgfVar != null) {
                        ugfVar.V = tgfVar.b;
                        ugfVar.W = tgfVar.c;
                        i = ugfVar.f0;
                        ugfVar.a0 = i;
                        i2 = ugfVar.g0;
                        ugfVar.b0 = i2;
                    } else {
                        return;
                    }
                }
                ugfVar.T = z4;
                float f = i / i2;
                if (f > 1.0f) {
                    i3 = (int) (M / f);
                } else {
                    M = (int) (M * f);
                    i3 = M;
                }
                ViewGroup.LayoutParams layoutParams = ugfVar.getLayoutParams();
                if (ugfVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                    layoutParams.width = M;
                    layoutParams.height = i3;
                    ugfVar.setVisibility(0);
                    ugfVar.requestLayout();
                }
            }
        }
    }

    @Override
    public final sp6 X0() {
        return null;
    }

    @Override
    public final void a(String str) {
        r2f r2fVar = (r2f) this.b;
        r2fVar.Y1 = str;
        r2fVar.d2.O(true);
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                ((dv5) obj2).c((n63) obj);
                return;
            default:
                ((k1f) obj2).a((cb4) obj);
                return;
        }
    }

    @Override
    public final void b(Canvas canvas) {
        a4f a4fVar = (a4f) this.b;
        canvas.save();
        canvas.translate(a4fVar.a.getX(), a4fVar.a.getY());
        a4fVar.a.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void d() {
        ((pre) this.b).e();
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLRPC.PhotoSize lambda$readParams$0;
        TLRPC.PhotoSize lambda$readParams$02;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                lambda$readParams$0 = ((TLRPC.TL_stickerSet) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$0;
            default:
                lambda$readParams$02 = ((TLRPC.TL_stickerSet_layer143) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$02;
        }
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        r8f r8fVar = (r8f) this.b;
        v6f G = r8fVar.V1.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof voc) {
                voc vocVar = (voc) obj;
                TL_stars.StarGift starGift = vocVar.gift;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    v4b v4bVar = new v4b(r8fVar.getContext(), r8fVar.a, r8fVar.R1, r8fVar.K0, null);
                    v4bVar.P2 = r8fVar.T1.b.contains(vocVar);
                    v4bVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                    v4bVar.show();
                }
            }
        }
    }

    @Override
    public final boolean f(int i, View view) {
        ((eve) this.b).N.f(i, view);
        return true;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return fua.j(recyclerView);
    }

    @Override
    public final long mo17get() {
        yff yffVar = ((vk8) this.b).a.J2;
        if (yffVar != null) {
            return yffVar.S();
        }
        return 0L;
    }

    @Override
    public final Object h() {
        a2a a2aVar = (a2a) ((dc0) this.b).i;
        SQLiteDatabase a = a2aVar.a();
        a.beginTransaction();
        try {
            a.compileStatement("DELETE FROM log_event_dropped").execute();
            a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + a2aVar.b.f()).execute();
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
        ((k9b) this.b).getClass();
        return ((i9b) view).a;
    }

    @Override
    public final void invoke(Object obj) {
        rx9 rx9Var = (rx9) obj;
        ((h1f) ((hj8) this.b).b).p.getClass();
        rx9Var.a[0] = true;
        rx9Var.b.countDown();
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 2:
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((npb) obj3).i0((v6f) obj);
                return;
            default:
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ((cre) obj3).i0((v6f) obj, (View) obj2);
                return;
        }
    }

    @Override
    public final int k() {
        return yle.u0(yle.U6, ((xaf) this.b).K0);
    }

    @Override
    public final boolean l(dc7 dc7Var, ClickableSpan clickableSpan) {
        String str;
        h2f h2fVar = (h2f) this.b;
        if (clickableSpan instanceof URLSpan) {
            str = ((URLSpan) clickableSpan).getURL();
        } else {
            str = null;
        }
        if (h2fVar.M1 != null) {
            if (!(clickableSpan instanceof c7f)) {
                if (str != null) {
                    if (!str.startsWith("#") && !str.startsWith("$")) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            h2fVar.K0((URLSpan) clickableSpan, h2fVar.y1);
            return true;
        }
        return false;
    }

    @Override
    public final void m(int i) {
        ubf ubfVar = ((v6f) this.b).D;
        if (ubfVar != null) {
            ubfVar.a(Integer.valueOf(i));
        }
    }

    @Override
    public final void q(int i) {
        gbf gbfVar = (gbf) this.b;
        if (gbfVar.h == null && !gbfVar.f.e()) {
            gbfVar.w.f.e(false, true);
        }
        gbfVar.f();
    }

    @Override
    public final boolean q1(int i) {
        return true;
    }

    @Override
    public final void s(long j, r88 r88Var) {
        cyg.b(j, r88Var, ((r9a) this.b).c);
    }

    @Override
    public final void t(RecyclerView recyclerView) {
        y69.a(recyclerView);
    }

    @Override
    public final sp6 t0() {
        return null;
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
            case 6:
                ThemeActivity themeActivity = ((ime) obj).a;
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
                    xle Q0 = yle.Q0("Blue");
                    xle B0 = yle.B0();
                    SparseArray sparseArray = Q0.e0;
                    byte b2 = yle.n;
                    wle wleVar = (wle) sparseArray.get(b2);
                    if (wleVar != null) {
                        tle tleVar = new tle();
                        tleVar.c = "d";
                        tleVar.a = "Blue_99_wp.jpg";
                        tleVar.b = "Blue_99_wp.jpg";
                        wleVar.y = tleVar;
                        Q0.v(tleVar);
                    }
                    if (Q0 != B0) {
                        Q0.u(b2);
                        yle.y1(Q0, true, false, true, false, false);
                        themeActivity.c.K1(Q0, null);
                        themeActivity.c.E0(0);
                        return;
                    } else if (Q0.c0 != b2) {
                        if (themeActivity.f == 1) {
                            z = true;
                        }
                        yle.K1(B0, z, b2, null);
                        themeActivity.a.g(themeActivity.y0);
                        return;
                    } else {
                        yle.t1(true);
                        return;
                    }
                }
                return;
            case 7:
                ooe ooeVar = ((xne) obj).a;
                xle xleVar = ooeVar.j0;
                yle.i0(xleVar, ooeVar.w, true);
                yle.o();
                yle.s1(false, false);
                ex7.e().k(280, xleVar, Boolean.valueOf(ooeVar.k0), null, -1);
                ooeVar.finishFragment();
                return;
            default:
                ((i6f) ((sv8) obj).b).M0(true);
                return;
        }
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        int a;
        lmb lmbVar = (lmb) this.b;
        int i = 0;
        ex5 J0 = nm.J0(b4gVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lmbVar.w.getLayoutParams();
        if (!lmbVar.c) {
            i = b4gVar.d();
        }
        marginLayoutParams.topMargin = i;
        if (lmbVar.c) {
            a = b4gVar.a.f(2).d;
        } else {
            a = b4gVar.a();
        }
        marginLayoutParams.bottomMargin = a;
        marginLayoutParams.leftMargin = J0.a;
        marginLayoutParams.rightMargin = J0.c;
        zlb zlbVar = lmbVar.s;
        if (zlbVar != null) {
            zlbVar.requestLayout();
        }
        amb ambVar = lmbVar.w;
        if (ambVar != null) {
            ambVar.requestLayout();
        }
        return b4g.b;
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    public tlb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void o() {
    }

    @Override
    public final void H1(ArrayList arrayList) {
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
