package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.os.Trace;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.l;
public final class bd extends View {
    public final byte a;
    public final Object b;
    public Object c;
    public Object d;

    public bd(Activity activity, byte b) {
        super(activity);
        this.a = b;
        switch (b) {
            case 12:
                super(activity);
                Paint paint = new Paint(1);
                this.b = paint;
                paint.setColor(-14538189);
                ce0 ce0Var = new ce0(this, false);
                this.c = ce0Var;
                ce0Var.p = pm.M(100.0f);
                ce0Var.o = pm.M(30.0f);
                ce0Var.x = false;
                ce0Var.s = pm.M(24.0f);
                ce0Var.h(pm.M(18.0f));
                ce0Var.t = 0.58f;
                return;
            default:
                this.b = new zn0(320L, this, t43.h);
                this.c = activity.getResources().getDrawable(2131232521).mutate();
                this.d = activity.getResources().getDrawable(2131231514).mutate();
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                RectF rectF = (RectF) this.c;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                qca qcaVar = (qca) obj;
                ave.H1(this, ((wu1) this.d).q1, qcaVar);
                canvas.drawRoundRect(rectF, pm.M(18.0f), pm.M(18.0f), qcaVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                return;
            case 6:
                int[] iArr = (int[]) obj;
                wb wbVar = (wb) this.c;
                ed5 ed5Var = (ed5) this.d;
                Matrix matrix = ed5Var.f;
                if (ed5Var.h > 0.0f && ed5Var.d != null) {
                    matrix.reset();
                    float width = getWidth() / ed5Var.c.getWidth();
                    matrix.postScale(width, width);
                    ed5Var.e.setLocalMatrix(matrix);
                    ed5Var.d.setAlpha((int) (ed5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ed5Var.d);
                } else {
                    canvas2 = canvas;
                }
                if (wbVar.isAttachedToWindow() && wbVar.getAlpha() > 0.5f) {
                    wbVar.getLocationInWindow(iArr);
                } else {
                    ed5Var.dismiss();
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - wbVar.getScaleX()) * wbVar.getMeasuredWidth()), iArr[1] - ((1.0f - wbVar.getScaleY()) * wbVar.getMeasuredHeight()));
                if (((fd5) wbVar.b).a(canvas2, wbVar.getMeasuredWidth(), ed5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                return;
            case 7:
                super.dispatchDraw(canvas);
                int M = pm.M(48.0f);
                mg5 mg5Var = (mg5) this.d;
                int i = M + ((int) mg5Var.b.f);
                Paint paint = (Paint) obj;
                paint.setColor(mg5Var.getThemedColor(ave.m8));
                RectF rectF2 = (RectF) this.c;
                rectF2.set(0.0f, 0.0f, getMeasuredWidth(), mg5.m0(mg5Var).getMeasuredHeight() + i);
                mg5Var.u0(canvas, rectF2, paint);
                return;
            case 10:
                u7f u7fVar = (u7f) this.d;
                wo woVar = u7fVar.e;
                float i2 = woVar.i();
                if (i2 > 0.0f) {
                    float V1 = pm.V1(0.6f, 1.0f, i2);
                    float max = Math.max(pm.M(16.66f), woVar.c() + pm.M(10.0f));
                    RectF rectF3 = pm.P;
                    rectF3.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(V1, V1, rectF3.centerX(), rectF3.centerY());
                    go goVar = (go) obj;
                    goVar.setColor(goVar.b.a(ave.u0(u7fVar.M, goVar.a), false));
                    goVar.setColor(en2.f(u7fVar.J, goVar.getColor(), u7f.a(u7fVar)));
                    goVar.setAlpha((int) (goVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF3, pm.M(8.33f), pm.M(8.33f), goVar);
                    woVar.p(rectF3);
                    woVar.C = (int) (i2 * 255.0f);
                    woVar.u(ave.u0(ave.Q8, (wue) this.c));
                    woVar.draw(canvas);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 9:
                super.onAttachedToWindow();
                ((ImageReceiver) this.c).H();
                return;
            case 10:
            case 12:
            default:
                super.onAttachedToWindow();
                return;
            case 11:
                super.onAttachedToWindow();
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                this.d = viewTreeObserver;
                viewTreeObserver.addOnDrawListener((wt4) this.c);
                return;
            case 13:
                super.onAttachedToWindow();
                if (((q39) this.c) != null) {
                    postDelayed((tof) this.d, 200L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 9:
                super.onDetachedFromWindow();
                ((ImageReceiver) this.c).J();
                return;
            case 10:
            case 12:
            default:
                super.onDetachedFromWindow();
                return;
            case 11:
                super.onDetachedFromWindow();
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.d;
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    ((ViewTreeObserver) this.d).removeOnDrawListener((wt4) this.c);
                }
                this.d = null;
                return;
            case 13:
                super.onDetachedFromWindow();
                tof tofVar = (tof) this.d;
                removeCallbacks(tofVar);
                tofVar.run();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        byte b = this.a;
        float f2 = 1.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                RectF rectF = (RectF) this.c;
                Paint paint = (Paint) obj;
                paint.setColor(ave.q1((((((float) Math.sin(SystemClock.elapsedRealtime() / 220.0d)) * 0.5f) + 0.5f) * 0.05f) + 0.06f, ave.u0(ave.y8, ((dd) this.d).d)));
                if (rf6.a0) {
                    M = getWidth() - pm.M(16.0f);
                } else {
                    M = pm.M(16.0f);
                }
                float f3 = M;
                if (rf6.a0) {
                    f2 = -1.0f;
                }
                rectF.set(Math.min(f3, (pm.M(110.0f) * f2) + f3), pm.M(11.0f), Math.max(f3, (pm.M(110.0f) * f2) + f3), pm.M(23.0f));
                canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint);
                rectF.set(Math.min(f3, (pm.M(170.0f) * f2) + f3), pm.M(32.0f), Math.max(f3, (f2 * pm.M(170.0f)) + f3), pm.M(42.0f));
                canvas.drawRoundRect(rectF, pm.M(5.0f), pm.M(5.0f), paint);
                invalidate();
                return;
            case 1:
                nw nwVar = (nw) this.d;
                if (nwVar.c != null) {
                    canvas.save();
                    l.s((gm5) obj, canvas, nwVar, 0);
                    nwVar.c.d(canvas, this);
                    canvas.restore();
                    nwVar.c.s = (int) getX();
                    nwVar.c.w = (int) getY();
                    return;
                }
                return;
            case 2:
            case 6:
            case 7:
            case 10:
            default:
                super.onDraw(canvas);
                return;
            case 3:
                int[] iArr = (int[]) this.c;
                int[] iArr2 = (int[]) obj;
                org.telegram.ui.Components.l lVar = (org.telegram.ui.Components.l) this.d;
                if (lVar.P != null && lVar.getVisibility() == 0) {
                    lVar.getLocationInWindow(iArr2);
                    getLocationInWindow(iArr);
                    lVar.P.d(canvas, iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                    return;
                }
                return;
            case 4:
                int width = getWidth();
                float M2 = pm.M(10.0f);
                float M3 = (width - M2) - pm.M(10.0f);
                float height = getHeight() - pm.M(8.0f);
                do4 do4Var = (do4) this.d;
                float f4 = do4Var.N;
                if (f4 != 0.0f) {
                    f = M2;
                    canvas.drawLine(f, height, (f4 * M3) + M2, height, (Paint) this.c);
                } else {
                    f = M2;
                }
                canvas.drawLine(f, height, (M3 * do4Var.M) + f, height, (Paint) obj);
                return;
            case 5:
                RectF rectF2 = (RectF) this.c;
                Paint paint2 = (Paint) obj;
                if (((twc) this.d) != null) {
                    if (paint2.getShader() == null && getWidth() > 0) {
                        twc twcVar = (twc) this.d;
                        paint2.setShader(new RadialGradient(getWidth() / 2.0f, getHeight() / 2.0f, getWidth() * 0.7f, new int[]{twcVar.center_color | (-16777216), twcVar.edge_color | (-16777216)}, (float[]) null, Shader.TileMode.CLAMP));
                    }
                    rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                    canvas.drawRoundRect(rectF2, pm.M(6.0f), pm.M(6.0f), paint2);
                    return;
                }
                return;
            case 8:
                super.onDraw(canvas);
                float f5 = ((zn0) obj).e;
                ct3.b(canvas, (Drawable) this.c, 1.0f - f5);
                ct3.b(canvas, (Drawable) this.d, f5);
                return;
            case 9:
                int width2 = (getWidth() / 2) - (pm.M(156.0f) / 2);
                int height2 = (getHeight() / 2) - pm.M(30.0f);
                nxa nxaVar = (nxa) obj;
                nxaVar.setBounds(width2, height2, pm.M(60.0f) + width2, pm.M(60.0f) + height2);
                nxaVar.draw(canvas);
                canvas.save();
                canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
                ((Drawable) this.d).draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = (ImageReceiver) this.c;
                imageReceiver.g0(pm.M(96.0f) + width2, height2, pm.M(60.0f), pm.M(60.0f));
                imageReceiver.g(canvas);
                return;
            case 11:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((ed9) obj).iterator();
                    while (it.hasNext()) {
                        ((b35) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 12:
                ce0 ce0Var = (ce0) this.c;
                if (((ore) this.d) != null) {
                    float c = ce0Var.c() + pm.M(4.0f) + pm.M(7.0f) + ((ore) this.d).c + pm.M(13.0f);
                    RectF rectF3 = pm.P;
                    rectF3.set((getWidth() - c) / 2.0f, 0.0f, (getWidth() + c) / 2.0f, getHeight());
                    float M4 = pm.M(30.0f) / 2.0f;
                    canvas.drawRoundRect(rectF3, M4, M4, (Paint) obj);
                    canvas.save();
                    canvas.translate(rectF3.left + pm.M(4.0f), 0.0f);
                    ce0Var.g(canvas);
                    canvas.translate(ce0Var.A + pm.M(7.0f), 0.0f);
                    ((ore) this.d).c(0.0f, M4, 1.0f, -1, canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 13:
                r39 r39Var = (r39) obj;
                r39Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (r39Var.o < 1.0f || r39Var.l > 0) {
                    invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        bd bdVar;
        int i3;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        switch (this.a) {
            case 1:
                iy iyVar = (iy) this.c;
                gm5 gm5Var = (gm5) this.b;
                nw nwVar = (nw) this.d;
                llc llcVar = nwVar.f;
                int i4 = 1;
                if (llcVar != null) {
                    if (nwVar.h == null) {
                        urc urcVar = llcVar.text;
                        int M = pm.M(5000.0f);
                        HashSet hashSet = l.g1;
                        CharSequence z = l.z(gm5Var, iyVar.I, this, urcVar, urcVar, llcVar, M);
                        bdVar = this;
                        nwVar.h = z;
                        llc llcVar2 = nwVar.f;
                        boolean z2 = llcVar2.diff;
                        String str = llcVar2.language;
                        if (z2) {
                            nwVar.h = nwVar.a(z, str);
                        } else if (!TextUtils.isEmpty(str)) {
                            nwVar.h = tk2.b(nwVar.h, nwVar.f.language);
                        }
                    } else {
                        bdVar = this;
                    }
                    gx m = l.m(gm5Var, bdVar, nwVar.h, null, pm.M(5000.0f), 0, nwVar.f, iyVar);
                    nwVar.c = m;
                    if (m != null) {
                        i3 = m.d.getHeight();
                        int lineCount = nwVar.c.d.getLineCount();
                        int i5 = 1;
                        for (int i6 = 0; i6 < lineCount; i6++) {
                            i5 = Math.max((int) Math.ceil(nwVar.c.d.getLineWidth(i6)), i5);
                        }
                        if (nwVar.f.diff && (staticLayout2 = nwVar.c.d) != null) {
                            i5 = Math.max((int) Math.ceil(staticLayout2.getPaint().measureText("m") * nwVar.f.diffColumns), i5);
                        }
                        nwVar.r = 0;
                        if (nwVar.f.continuesNext && (staticLayout = nwVar.c.d) != null && staticLayout.getLineCount() > 1) {
                            StaticLayout staticLayout3 = nwVar.c.d;
                            int lineCount2 = staticLayout3.getLineCount() - 1;
                            int max = Math.max(0, (staticLayout3.getLineBottom(0) - staticLayout3.getLineTop(0)) - (staticLayout3.getLineBottom(lineCount2) - staticLayout3.getLineTop(lineCount2)));
                            nwVar.r = max;
                            i3 = max + i3;
                        }
                        i4 = i5;
                    } else {
                        i3 = 0;
                    }
                } else {
                    bdVar = this;
                    i3 = 1;
                }
                bdVar.setMeasuredDimension(pm.M(32.0f) + i4, i3);
                return;
            case 9:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(100.0f), 1073741824));
                return;
            case 10:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(pm.M(16.66f), ((u7f) this.d).e.d + pm.M(10.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(16.66f), 1073741824));
                return;
            case 12:
                setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(30.0f));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 8:
                super.onSizeChanged(i, i2, i3, i4);
                float f = i / 2.0f;
                float f2 = i2 / 2.0f;
                ct3.d((Drawable) this.c, f, f2, 17);
                ct3.d((Drawable) this.d, f, f2, 17);
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                gm5 gm5Var = (gm5) this.b;
                iy iyVar = (iy) this.c;
                nw nwVar = (nw) this.d;
                if (!l.i(gm5Var, iyVar, motionEvent, nwVar, nwVar.c, 0, 0) && !super.onTouchEvent(motionEvent)) {
                    return false;
                }
                return true;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 10:
                if (((u7f) this.d).e != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public bd(dd ddVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.d = ddVar;
        this.b = new Paint(1);
        this.c = new RectF();
    }

    public bd(mg5 mg5Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.d = mg5Var;
        this.c = new RectF();
        this.b = new Paint(1);
    }

    public bd(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 11:
                super(context);
                this.b = new ed9(0, false);
                this.c = new wt4(this, (byte) 1);
                return;
            default:
                this.b = new Paint(1);
                this.c = new RectF();
                return;
        }
    }

    public bd(do4 do4Var, Activity activity) {
        super(activity);
        this.a = (byte) 4;
        this.d = do4Var;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(pm.M(2.0f));
        paint2.setColor(paint.getColor());
        paint2.setAlpha((int) (paint.getAlpha() * 0.3f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(pm.M(2.0f));
    }

    public bd(u7f u7fVar, Context context, wue wueVar) {
        super(context);
        this.a = (byte) 10;
        this.d = u7fVar;
        this.c = wueVar;
        this.b = new go(this, wueVar);
        u7fVar.e.setCallback(this);
    }

    public bd(org.telegram.ui.Components.l lVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.d = lVar;
        this.b = new int[2];
        this.c = new int[2];
    }

    public bd(Context context, q39 q39Var) {
        super(context);
        this.a = (byte) 13;
        r39 r39Var = new r39();
        this.b = r39Var;
        this.d = new tof(this, (byte) 20);
        if (r39Var.y != -16777216 || r39Var.z == null) {
            r39Var.y = -16777216;
            r39Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.c = q39Var;
    }

    public bd(wu1 wu1Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.d = wu1Var;
        this.c = new RectF();
        this.b = new qca(wu1Var.Na);
    }

    public bd(Context context, fwc fwcVar, TLObject tLObject) {
        super(context);
        this.a = (byte) 9;
        nxa nxaVar = new nxa(this, fwcVar, 60, 0.27f);
        this.b = nxaVar;
        nxaVar.O = (byte) 3;
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.n(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.o0(pm.M(30.0f));
        imageReceiver.S(tLObject, nd0Var, null);
        Drawable mutate = context.getDrawable(2131231007).mutate();
        this.d = mutate;
        bwe.x(this, mutate, ave.t6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(pm.M(-12.0f), pm.M(-12.0f), pm.M(12.0f), pm.M(12.0f));
    }

    public bd(ed5 ed5Var, LaunchActivity launchActivity, wb wbVar) {
        super(launchActivity);
        this.a = (byte) 6;
        this.d = ed5Var;
        this.c = wbVar;
        this.b = new int[2];
    }

    public bd(nw nwVar, Activity activity, gm5 gm5Var, iy iyVar) {
        super(activity);
        this.a = (byte) 1;
        this.d = nwVar;
        this.b = gm5Var;
        this.c = iyVar;
    }
}
