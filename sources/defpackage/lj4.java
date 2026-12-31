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
public final class lj4 implements Runnable {
    public final byte a;
    public final Object b;

    public lj4(Object obj, byte b) {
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
                ((FiltersSetupActivity) ((pv) obj).j3).getMessagesController().t3();
                return;
            case 1:
                nj4 nj4Var = (nj4) obj;
                nj4Var.s.a();
                nj4Var.n.invalidate();
                nj4Var.L.n0(true);
                return;
            case 2:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((pi4) obj).g;
                if (!zhf.h(zhf.w0).p()) {
                    ArrayList V0 = filtersSetupActivity.getMessagesController().V0();
                    int i3 = 0;
                    while (true) {
                        if (i3 < V0.size()) {
                            if (((mf7) V0.get(i3)).d() && i3 != 0) {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList = filtersSetupActivity2.getMessagesController().L0;
                                if (i3 >= 0 && i3 < arrayList.size()) {
                                    arrayList.add(0, (mf7) arrayList.remove(i3));
                                    for (int i4 = 0; i4 <= i3; i4++) {
                                        ((mf7) arrayList.get(i4)).f = i4;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.n0(true);
                                }
                                filtersSetupActivity.a.B0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                j41.b0(filtersSetupActivity).J(2131624018, pm.X2(rf6.a0("LimitReachedReorderFolder", null, 2131748580, rf6.M0(2131750730, null))), rf6.M0(2131746566, null), 5000, false, new kj4(filtersSetupActivity, (byte) 2)).j();
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                filtersSetupActivity.m0(null);
                return;
            case 3:
                ((CancellationSignal) obj).cancel();
                return;
            case 4:
                zl4 zl4Var = (zl4) obj;
                if (!zl4Var.c) {
                    zl4Var.setLayerType(0, null);
                    return;
                }
                return;
            case 5:
                ((vn4) obj).invalidate();
                return;
            case 6:
                do4 do4Var = (do4) ((v33) obj).b;
                do4Var.k.invalidate();
                do4Var.l.requestLayout();
                return;
            case 7:
                ((bo4) obj).invalidate();
                return;
            case 8:
                qo4 qo4Var = (qo4) ((ff) obj).b;
                qo4Var.k();
                qo4Var.j();
                return;
            case 9:
                qo4 qo4Var2 = ((mo4) obj).b;
                qo4Var2.c.dismiss();
                qo4Var2.f.removeAllViews();
                return;
            case 10:
                ((mo4) obj).b.c.dismiss();
                return;
            case 11:
                bq4 bq4Var = (bq4) obj;
                synchronized (bq4Var.c) {
                    if (bq4Var.g != null) {
                        try {
                            mq4 d = bq4Var.d();
                            int i5 = d.e;
                            if (i5 == 2) {
                                synchronized (bq4Var.c) {
                                }
                            }
                            if (i5 == 0) {
                                int i6 = b8f.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = bq4Var.a;
                                mq4[] mq4VarArr = {d};
                                wdi wdiVar = qef.a;
                                pdi.a("TypefaceCompat.createFromFontInfo");
                                try {
                                    Typeface b2 = qef.a.b(context, mq4VarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer d2 = ydi.d(bq4Var.a, d.a);
                                    if (d2 != null && b2 != null) {
                                        try {
                                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                            sca scaVar = new sca(b2, b4i.a(d2));
                                            Trace.endSection();
                                            synchronized (bq4Var.c) {
                                                svh svhVar = bq4Var.g;
                                                if (svhVar != null) {
                                                    svhVar.b(scaVar);
                                                }
                                            }
                                            bq4Var.b();
                                            return;
                                        } catch (Throwable th) {
                                            int i7 = b8f.a;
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
                            synchronized (bq4Var.c) {
                                svh svhVar2 = bq4Var.g;
                                if (svhVar2 != null) {
                                    svhVar2.a(th2);
                                }
                                bq4Var.b();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 12:
                Iterator it = ((os4) obj).n.iterator();
                if (!it.hasNext()) {
                    return;
                }
                throw zo6.l(it);
            case 13:
                e T = LaunchActivity.T();
                ((jt4) obj).dismiss();
                if (T != null && !(T instanceof wzf)) {
                    T.presentFragment(new wzf());
                    return;
                }
                return;
            case 14:
                mt4 mt4Var = (mt4) obj;
                int i8 = mt4Var.O + 1;
                mt4Var.O = i8;
                int[] c = ong.c(i8);
                mt4Var.Q = c;
                mt4Var.c(c, 1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                mt4Var.T = ofFloat;
                ofFloat.addUpdateListener(new kt4(mt4Var, (byte) 0));
                mt4Var.T.addListener(new lt4(mt4Var, (byte) 0));
                mt4Var.T.setDuration(320L);
                mt4Var.T.setInterpolator(t43.h);
                mt4Var.T.start();
                int[] iArr = {2, 3, 4};
                do {
                    i = iArr[Utilities.c.nextInt(3)];
                } while (i == mt4Var.a0);
                mt4Var.a0 = i;
                while (true) {
                    int[] iArr2 = mt4Var.V;
                    if (i2 < iArr2.length) {
                        mt4Var.W[i2] = iArr2[i2];
                        if (iArr2[i2] != 0) {
                            iArr2[i2] = i;
                        }
                        i2++;
                    } else {
                        ValueAnimator valueAnimator = mt4Var.d0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        mt4Var.d0 = ofFloat2;
                        ofFloat2.addUpdateListener(new kt4(mt4Var, (byte) 2));
                        mt4Var.d0.setDuration(300L);
                        ValueAnimator valueAnimator2 = mt4Var.d0;
                        t43 t43Var = t43.g;
                        valueAnimator2.setInterpolator(t43Var);
                        mt4Var.d0.start();
                        ValueAnimator valueAnimator3 = mt4Var.e0;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        mt4Var.e0 = ofFloat3;
                        ofFloat3.addUpdateListener(new kt4(mt4Var, (byte) 3));
                        mt4Var.e0.addListener(new lt4(mt4Var, (byte) 1));
                        mt4Var.e0.setDuration(320L);
                        mt4Var.e0.setInterpolator(t43Var);
                        mt4Var.e0.start();
                        return;
                    }
                }
            case 15:
                ((jw4) obj).b(null);
                return;
            case 16:
                ((mw4) obj).E();
                return;
            case 17:
                cx4 cx4Var = (cx4) obj;
                wz0 wz0Var = cx4Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                wz0Var.a = -1L;
                wz0Var.b = uptimeMillis;
                if (a.x) {
                    cx4Var.i = true;
                    return;
                } else {
                    cx4Var.d(1, 0);
                    return;
                }
            case 18:
                c53 c53Var = (c53) obj;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                cx4 cx4Var2 = (cx4) c53Var.b;
                wz0 wz0Var2 = cx4Var2.l;
                if (!cx4Var2.m) {
                    wz0Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    wz0Var2.a = j;
                } else {
                    long j2 = wz0Var2.a;
                    if (j2 < 0) {
                        j = Math.max(300 + uptimeMillis2, wz0Var2.b + 1000);
                        wz0Var2.a = j;
                    } else {
                        j = j2;
                    }
                }
                pm.r(((cx4) c53Var.b).k);
                pm.i3(((cx4) c53Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 19:
                RecyclerView recyclerView = (RecyclerView) obj;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 20:
                az4 az4Var = ((zy4) obj).r;
                sq8 sq8Var = new sq8(az4Var.q1, az4Var.a, null, null, null, az4Var.K0);
                sq8Var.D2 = true;
                sq8Var.W1 = true;
                az4Var.q1.showDialog(sq8Var);
                return;
            case 21:
                nz4 nz4Var = (nz4) obj;
                int i9 = nz4.U1;
                if (!nz4Var.L && nz4Var.O1 > 0) {
                    ValueAnimator valueAnimator4 = nz4Var.S1;
                    if (valueAnimator4 != null) {
                        valueAnimator4.cancel();
                    }
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    nz4Var.S1 = ofFloat4;
                    ofFloat4.addUpdateListener(new m44(nz4Var, nz4Var.O1, new int[1], (byte) 1));
                    nz4Var.S1.setDuration(250L);
                    nz4Var.S1.setInterpolator(kb.w);
                    nz4Var.S1.start();
                    return;
                }
                return;
            case 22:
                ((uh9) ((g88) obj).b).B0();
                return;
            case 23:
                d05 d05Var = (d05) obj;
                Drawable drawable = d05Var.T;
                if (drawable != null && !d05Var.e0) {
                    drawable.setAlpha(255);
                }
                d05Var.a.setAlpha(1.0f);
                if (d05Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) d05Var.getParent()).removeView(d05Var);
                }
                Runnable runnable = d05Var.U;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 24:
                EditTextBoldCursor editTextBoldCursor = ((x05) obj).q1;
                editTextBoldCursor.requestFocus();
                pm.J3(editTextBoldCursor);
                return;
            case 25:
                kgf kgfVar = ((d25) obj).S1;
                if (kgfVar != null) {
                    kgfVar.O(false);
                    return;
                }
                return;
            case 26:
                ((u15) obj).c();
                return;
            case 27:
                ((a25) obj).invalidateSelf();
                return;
            case 28:
                c25 c25Var = (c25) obj;
                y2b y2bVar = c25Var.e;
                if (y2bVar != null) {
                    y2bVar.d();
                    c25Var.invalidateSelf();
                    return;
                }
                return;
            default:
                ((t45) obj).k();
                return;
        }
    }
}
