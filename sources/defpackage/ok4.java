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
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.FiltersSetupActivity;
public final class ok4 implements Runnable {
    public final byte a;
    public final Object b;

    public ok4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        x75 x75Var = (x75) this.b;
        synchronized (x75Var) {
            if (x75Var.a) {
                return;
            }
            x75Var.a = true;
            Runnable runnable = x75Var.b;
            if (runnable != null) {
                runnable.run();
                x75Var.b = null;
            }
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ((FiltersSetupActivity) ((cv) this.b).h3).getMessagesController().q3();
                return;
            case 1:
                qk4 qk4Var = (qk4) this.b;
                qk4Var.s.a();
                qk4Var.n.invalidate();
                qk4Var.I.g0(true);
                return;
            case 2:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((qj4) this.b).g;
                if (!njc.h(njc.t0).p()) {
                    ArrayList T0 = filtersSetupActivity.getMessagesController().T0();
                    int i = 0;
                    while (true) {
                        if (i < T0.size()) {
                            if (((di7) T0.get(i)).d() && i != 0) {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList = filtersSetupActivity2.getMessagesController().I0;
                                if (i >= 0 && i < arrayList.size()) {
                                    arrayList.add(0, (di7) arrayList.remove(i));
                                    for (int i2 = 0; i2 <= i; i2++) {
                                        ((di7) arrayList.get(i2)).f = i2;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.g0(true);
                                }
                                filtersSetupActivity.a.z0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                m41.b0(filtersSetupActivity).J(2131624018, bm.V2(kh6.a0("LimitReachedReorderFolder", null, 2131748679, kh6.M0(2131750765, null))), kh6.M0(2131746701, null), 5000, false, new nk4(filtersSetupActivity, (byte) 2)).j();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                filtersSetupActivity.f0(null);
                return;
            case 3:
                ((CancellationSignal) this.b).cancel();
                return;
            case 4:
                bn4 bn4Var = (bn4) this.b;
                if (!bn4Var.c) {
                    bn4Var.setLayerType(0, null);
                    return;
                }
                return;
            case 5:
                ((yo4) this.b).invalidate();
                return;
            case 6:
                gp4 gp4Var = (gp4) ((v53) this.b).b;
                gp4Var.j.invalidate();
                gp4Var.k.requestLayout();
                return;
            case 7:
                ((dp4) this.b).invalidate();
                return;
            case 8:
                tp4 tp4Var = (tp4) ((he) this.b).b;
                tp4Var.k();
                tp4Var.j();
                return;
            case 9:
                tp4 tp4Var2 = ((pp4) this.b).b;
                tp4Var2.c.dismiss();
                tp4Var2.f.removeAllViews();
                return;
            case 10:
                ((pp4) this.b).b.c.dismiss();
                return;
            case 11:
                fr4 fr4Var = (fr4) this.b;
                synchronized (fr4Var.c) {
                    if (fr4Var.h != null) {
                        try {
                            qr4 d = fr4Var.d();
                            int i3 = d.e;
                            if (i3 == 2) {
                                synchronized (fr4Var.c) {
                                }
                            }
                            if (i3 == 0) {
                                int i4 = z9c.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = fr4Var.a;
                                qr4[] qr4VarArr = {d};
                                jbf jbfVar = igc.a;
                                zaf.a("TypefaceCompat.createFromFontInfo");
                                try {
                                    Typeface b = igc.a.b(context, qr4VarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer d2 = mbf.d(fr4Var.a, d.a);
                                    if (d2 != null && b != null) {
                                        try {
                                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                            t7d t7dVar = new t7d(b, h3f.a(d2));
                                            Trace.endSection();
                                            synchronized (fr4Var.c) {
                                                jte jteVar = fr4Var.h;
                                                if (jteVar != null) {
                                                    jteVar.b(t7dVar);
                                                }
                                            }
                                            fr4Var.a();
                                            return;
                                        } catch (Throwable th) {
                                            int i5 = z9c.a;
                                            throw th;
                                        }
                                    }
                                    throw new RuntimeException("Unable to open file.");
                                } finally {
                                    Trace.endSection();
                                }
                            }
                            throw new RuntimeException("fetchFonts result is not OK. (" + i3 + ")");
                        } catch (Throwable th2) {
                            synchronized (fr4Var.c) {
                                jte jteVar2 = fr4Var.h;
                                if (jteVar2 != null) {
                                    jteVar2.a(th2);
                                }
                                fr4Var.a();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 12:
                Iterator it = ((ut4) this.b).n.iterator();
                if (!it.hasNext()) {
                    return;
                }
                throw j07.l(it);
            case 13:
                ((ix4) this.b).b(null);
                return;
            case 14:
                ((lx4) this.b).E();
                return;
            case 15:
                by4 by4Var = (by4) this.b;
                a01 a01Var = by4Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                a01Var.a = -1L;
                a01Var.b = uptimeMillis;
                if (a.x) {
                    by4Var.i = true;
                    return;
                } else {
                    by4Var.d(1, 0);
                    return;
                }
            case 16:
                c73 c73Var = (c73) this.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                by4 by4Var2 = (by4) c73Var.b;
                a01 a01Var2 = by4Var2.l;
                if (!by4Var2.m) {
                    a01Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    a01Var2.a = j;
                } else {
                    j = a01Var2.a;
                    if (j < 0) {
                        j = Math.max(300 + uptimeMillis2, a01Var2.b + 1000);
                        a01Var2.a = j;
                    }
                }
                bm.r(((by4) c73Var.b).k);
                bm.g3(((by4) c73Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 17:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 18:
                vz4 vz4Var = ((uz4) this.b).r;
                lt8 lt8Var = new lt8(vz4Var.n1, vz4Var.a, null, null, null, vz4Var.H0);
                lt8Var.A2 = true;
                lt8Var.T1 = true;
                vz4Var.n1.showDialog(lt8Var);
                return;
            case 19:
                g05 g05Var = (g05) this.b;
                Object obj = g05.M1;
                if (!g05Var.I && g05Var.H1 > 0) {
                    ValueAnimator valueAnimator = g05Var.L1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    g05Var.L1 = ofFloat;
                    ofFloat.addUpdateListener(new q54(g05Var, g05Var.H1, new int[1], (byte) 1));
                    g05Var.L1.setDuration(250L);
                    g05Var.L1.setInterpolator(kb.w);
                    g05Var.L1.start();
                    return;
                }
                return;
            case 20:
                ((lk9) this.b).a.u0();
                return;
            case 21:
                w05 w05Var = (w05) this.b;
                Drawable drawable = w05Var.Q;
                if (drawable != null && !w05Var.b0) {
                    drawable.setAlpha(255);
                }
                w05Var.a.setAlpha(1.0f);
                if (w05Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) w05Var.getParent()).removeView(w05Var);
                }
                Runnable runnable = w05Var.R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 22:
                EditTextBoldCursor editTextBoldCursor = ((q15) this.b).n1;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                return;
            case 23:
                bic bicVar = ((a35) this.b).P1;
                if (bicVar != null) {
                    bicVar.O(false);
                    return;
                }
                return;
            case 24:
                ((r25) this.b).d();
                return;
            case 25:
                ((x25) this.b).invalidateSelf();
                return;
            case 26:
                z25 z25Var = (z25) this.b;
                j8b j8bVar = z25Var.e;
                if (j8bVar != null) {
                    j8bVar.d();
                    z25Var.invalidateSelf();
                    return;
                }
                return;
            case 27:
                ((e55) this.b).k();
                return;
            case 28:
                a();
                return;
            default:
                ((h85) this.b).close();
                return;
        }
    }
}
