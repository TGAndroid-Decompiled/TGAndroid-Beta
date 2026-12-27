package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.CancellationSignal;
import android.os.SystemClock;
import android.os.Trace;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
public final class bp4 implements Runnable {
    public final byte a;
    public final Object b;

    public bp4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        int i;
        long j;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                op4 op4Var = ((cp4) obj).a;
                op4Var.h(op4Var.I, op4Var.J, op4Var.L, op4Var.K, op4Var.H, op4Var.N, op4Var.x, false);
                return;
            case 1:
                ((FiltersSetupActivity) ((cw) obj).j3).getMessagesController().v3();
                return;
            case 2:
                tp4 tp4Var = (tp4) obj;
                tp4Var.s.a();
                tp4Var.n.invalidate();
                tp4Var.L.o0(true);
                return;
            case 3:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((ro4) obj).g;
                if (!mfe.h(mfe.w0).p()) {
                    ArrayList V0 = filtersSetupActivity.getMessagesController().V0();
                    int i3 = 0;
                    while (true) {
                        if (i3 < V0.size()) {
                            if (((qp7) V0.get(i3)).d() && i3 != 0) {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList = filtersSetupActivity2.getMessagesController().L0;
                                if (i3 >= 0 && i3 < arrayList.size()) {
                                    arrayList.add(0, (qp7) arrayList.remove(i3));
                                    for (int i4 = 0; i4 <= i3; i4++) {
                                        ((qp7) arrayList.get(i4)).f = i4;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.o0(true);
                                }
                                filtersSetupActivity.a.B0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                x51.b0(filtersSetupActivity).J(2131624018, an.X2(qo6.a0("LimitReachedReorderFolder", null, 2131748583, qo6.M0(2131750730, null))), qo6.M0(2131746599, null), 5000, false, new rp4(filtersSetupActivity, (byte) 2)).j();
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                filtersSetupActivity.n0(null);
                return;
            case 4:
                ((CancellationSignal) obj).cancel();
                return;
            case 5:
                hs4 hs4Var = (hs4) obj;
                if (!hs4Var.c) {
                    hs4Var.setLayerType(0, null);
                    return;
                }
                return;
            case 6:
                ((eu4) obj).invalidate();
                return;
            case 7:
                mu4 mu4Var = (mu4) ((f83) obj).b;
                mu4Var.k.invalidate();
                mu4Var.l.requestLayout();
                return;
            case 8:
                ((ku4) obj).invalidate();
                return;
            case 9:
                zu4 zu4Var = (zu4) ((hf) obj).b;
                zu4Var.k();
                zu4Var.j();
                return;
            case 10:
                zu4 zu4Var2 = ((vu4) obj).b;
                zu4Var2.c.dismiss();
                zu4Var2.f.removeAllViews();
                return;
            case 11:
                ((vu4) obj).b.c.dismiss();
                return;
            case 12:
                nw4 nw4Var = (nw4) obj;
                synchronized (nw4Var.c) {
                    if (nw4Var.g != null) {
                        try {
                            yw4 d = nw4Var.d();
                            int i5 = d.e;
                            if (i5 == 2) {
                                synchronized (nw4Var.c) {
                                }
                            }
                            if (i5 == 0) {
                                int i6 = o5e.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = nw4Var.a;
                                yw4[] yw4VarArr = {d};
                                eah eahVar = bce.a;
                                v9h.a("TypefaceCompat.createFromFontInfo");
                                try {
                                    Typeface b2 = bce.a.b(context, yw4VarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer d2 = fah.d(nw4Var.a, d.a);
                                    if (d2 != null && b2 != null) {
                                        try {
                                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                            t5f t5fVar = new t5f(b2, q1h.a(d2));
                                            Trace.endSection();
                                            synchronized (nw4Var.c) {
                                                yrg yrgVar = nw4Var.g;
                                                if (yrgVar != null) {
                                                    yrgVar.b(t5fVar);
                                                }
                                            }
                                            nw4Var.b();
                                            return;
                                        } catch (Throwable th) {
                                            int i7 = o5e.a;
                                            throw th;
                                        }
                                    }
                                    throw new RuntimeException("Unable to open file.");
                                } finally {
                                    Trace.endSection();
                                }
                            }
                            throw new RuntimeException("fetchFonts result is not OK. (" + i5 + ")");
                        } catch (Throwable th2) {
                            synchronized (nw4Var.c) {
                                yrg yrgVar2 = nw4Var.g;
                                if (yrgVar2 != null) {
                                    yrgVar2.a(th2);
                                }
                                nw4Var.b();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 13:
                Iterator it = ((bz4) obj).n.iterator();
                if (!it.hasNext()) {
                    return;
                }
                throw qz6.k(it);
            case 14:
                e T = LaunchActivity.T();
                ((wz4) obj).dismiss();
                if (T != null && !(T instanceof pxe)) {
                    T.presentFragment(new pxe());
                    return;
                }
                return;
            case 15:
                a05 a05Var = (a05) obj;
                int i8 = a05Var.O + 1;
                a05Var.O = i8;
                int[] c = b05.c(i8);
                a05Var.Q = c;
                a05Var.c(c, 1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                a05Var.T = ofFloat;
                ofFloat.addUpdateListener(new xz4(a05Var, (byte) 0));
                a05Var.T.addListener(new zz4(a05Var, (byte) 0));
                a05Var.T.setDuration(320L);
                a05Var.T.setInterpolator(d93.h);
                a05Var.T.start();
                int[] iArr = {2, 3, 4};
                do {
                    i = iArr[Utilities.c.nextInt(3)];
                } while (i == a05Var.a0);
                a05Var.a0 = i;
                while (true) {
                    int[] iArr2 = a05Var.V;
                    if (i2 < iArr2.length) {
                        a05Var.W[i2] = iArr2[i2];
                        if (iArr2[i2] != 0) {
                            iArr2[i2] = i;
                        }
                        i2++;
                    } else {
                        ValueAnimator valueAnimator = a05Var.d0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        a05Var.d0 = ofFloat2;
                        ofFloat2.addUpdateListener(new xz4(a05Var, (byte) 2));
                        a05Var.d0.setDuration(300L);
                        ValueAnimator valueAnimator2 = a05Var.d0;
                        d93 d93Var = d93.g;
                        valueAnimator2.setInterpolator(d93Var);
                        a05Var.d0.start();
                        ValueAnimator valueAnimator3 = a05Var.e0;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        a05Var.e0 = ofFloat3;
                        ofFloat3.addUpdateListener(new xz4(a05Var, (byte) 3));
                        a05Var.e0.addListener(new zz4(a05Var, (byte) 1));
                        a05Var.e0.setDuration(320L);
                        a05Var.e0.setInterpolator(d93Var);
                        a05Var.e0.start();
                        return;
                    }
                }
            case 16:
                ((y25) obj).b(null);
                return;
            case 17:
                ((b35) obj).E();
                return;
            case 18:
                s35 s35Var = (s35) obj;
                i11 i11Var = s35Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                i11Var.a = -1L;
                i11Var.b = uptimeMillis;
                if (a.x) {
                    s35Var.i = true;
                    return;
                } else {
                    s35Var.d(1, 0);
                    return;
                }
            case 19:
                m93 m93Var = (m93) obj;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                s35 s35Var2 = (s35) m93Var.b;
                i11 i11Var2 = s35Var2.l;
                if (!s35Var2.m) {
                    i11Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    i11Var2.a = j;
                } else {
                    long j2 = i11Var2.a;
                    if (j2 < 0) {
                        j = Math.max(300 + uptimeMillis2, i11Var2.b + 1000);
                        i11Var2.a = j;
                    } else {
                        j = j2;
                    }
                }
                an.r(((s35) m93Var.b).k);
                an.i3(((s35) m93Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 20:
                RecyclerView recyclerView = (RecyclerView) obj;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 21:
                q55 q55Var = ((p55) obj).r;
                j29 j29Var = new j29(q55Var.q1, q55Var.a, null, null, null, q55Var.K0);
                j29Var.D2 = true;
                j29Var.W1 = true;
                q55Var.q1.showDialog(j29Var);
                return;
            case 22:
                d65 d65Var = (d65) obj;
                int i9 = d65.U1;
                if (!d65Var.L && d65Var.O1 > 0) {
                    ValueAnimator valueAnimator4 = d65Var.S1;
                    if (valueAnimator4 != null) {
                        valueAnimator4.cancel();
                    }
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    d65Var.S1 = ofFloat4;
                    ofFloat4.addUpdateListener(new z94(d65Var, d65Var.O1, new int[1], (byte) 1));
                    d65Var.S1.setDuration(250L);
                    d65Var.S1.setInterpolator(kb.w);
                    d65Var.S1.start();
                    return;
                }
                return;
            case 23:
                ((st9) obj).a.F0();
                return;
            case 24:
                t65 t65Var = (t65) obj;
                Drawable drawable = t65Var.T;
                if (drawable != null && !t65Var.e0) {
                    drawable.setAlpha(255);
                }
                t65Var.a.setAlpha(1.0f);
                if (t65Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) t65Var.getParent()).removeView(t65Var);
                }
                Runnable runnable = t65Var.U;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 25:
                EditTextBoldCursor editTextBoldCursor = ((o75) obj).q1;
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
                return;
            case 26:
                wde wdeVar = ((x85) obj).S1;
                if (wdeVar != null) {
                    wdeVar.O(false);
                    return;
                }
                return;
            case 27:
                ((o85) obj).c();
                return;
            case 28:
                ((u85) obj).invalidateSelf();
                return;
            default:
                w85 w85Var = (w85) obj;
                hjb hjbVar = w85Var.e;
                if (hjbVar != null) {
                    hjbVar.d();
                    w85Var.invalidateSelf();
                    return;
                }
                return;
        }
    }
}
