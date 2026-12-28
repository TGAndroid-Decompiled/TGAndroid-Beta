package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
public final class kg5 extends FrameLayout {
    public final RectF H;
    public int I;
    public int J;
    public float K;
    public long L;
    public final float[] M;
    public boolean N;
    public final mg5 O;
    public final sa9 a;
    public final TextView b;
    public final d1c c;
    public final pa9 d;
    public boolean e;
    public float f;
    public float h;
    public int n;
    public double r;
    public final Paint s;
    public final Paint w;
    private Path x;
    public final float[] y;

    public kg5(mg5 mg5Var, Context context, d1c d1cVar) {
        super(context);
        Integer num;
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        this.O = mg5Var;
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.H = new RectF();
        this.M = new float[3];
        setWillNotDraw(false);
        this.c = d1cVar;
        this.r = pe2.H(d1cVar) / 20000.0f;
        this.K = 1.0f;
        setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        pa9 pa9Var = new pa9(2131624216, nm.M(24.0f), nm.M(24.0f), true, null);
        this.d = pa9Var;
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(pa9Var);
        if (this.r == 0.0d) {
            num = 1;
        } else {
            num = null;
        }
        imageView.setTag(num);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView((View) imageView, nqh.d(-2, 40.0f, i | 16, 0.0f, 0.0f, 0.0f, 0.0f));
        if (this.r == 0.0d) {
            i2 = 17;
        } else {
            i2 = 34;
        }
        pa9Var.L(i2);
        pa9Var.J(pa9Var.f - 1, false, true);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        cke.X(textView, aje.Qg, null);
        textView.setTextSize(1, 16.0f);
        double H = pe2.H(d1cVar) / 100.0d;
        Locale locale = Locale.US;
        double max = H > 0.0d ? Math.max(H, 1.0d) : 0.0d;
        textView.setText(((int) max) + "%");
        if (ki6.a0) {
            M = 0;
        } else {
            M = nm.M(43.0f);
        }
        if (ki6.a0) {
            i3 = nm.M(43.0f);
        } else {
            i3 = 0;
        }
        textView.setPadding(M, 0, i3, 0);
        addView(textView, nqh.e(-2, -2, (ki6.a0 ? 5 : 3) | 16));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(1.5f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(-1);
        int H2 = (int) (pe2.H(d1cVar) / 100.0d);
        int i5 = 0;
        while (true) {
            float[] fArr = this.M;
            if (i5 < fArr.length) {
                if (i5 == 0) {
                    i4 = 0;
                } else if (i5 == 1) {
                    i4 = 50;
                } else {
                    i4 = 150;
                }
                if (H2 > i4) {
                    fArr[i5] = 1.0f;
                } else {
                    fArr[i5] = 0.0f;
                }
                i5++;
            } else {
                return;
            }
        }
    }

    public final void a(double d, boolean z) {
        double d2;
        int i;
        TLObject O0;
        int i2;
        if (VoIPService.getSharedInstance() != null) {
            this.r = d;
            d1c d1cVar = this.c;
            d1cVar.volume = (int) (d * 20000.0d);
            int i3 = 0;
            d1cVar.volume_by_admin = false;
            d1cVar.flags |= 128;
            double H = pe2.H(d1cVar) / 100.0d;
            Locale locale = Locale.US;
            if (H > 0.0d) {
                d2 = Math.max(H, 1.0d);
            } else {
                d2 = 0.0d;
            }
            this.b.setText(((int) d2) + "%");
            VoIPService.getSharedInstance().setParticipantVolume(d1cVar, d1cVar.volume);
            Integer num = null;
            if (z) {
                long G1 = xa7.G1(d1cVar.peer);
                int i4 = (G1 > 0L ? 1 : (G1 == 0L ? 0 : -1));
                mg5 mg5Var = this.O;
                j5 j5Var = mg5Var.m1;
                if (i4 > 0) {
                    O0 = gj7.w1(j5Var.a).b2(Long.valueOf(G1));
                } else {
                    O0 = gj7.w1(j5Var.a).O0(Long.valueOf(-G1));
                }
                TLObject tLObject = O0;
                if (d1cVar.volume == 0) {
                    tf5 tf5Var = mg5Var.T4;
                    if (tf5Var != null) {
                        tf5Var.dismiss();
                        mg5Var.T4 = null;
                    }
                    mg5Var.P0(true);
                    if (mg5Var.C0()) {
                        i2 = 0;
                    } else {
                        i2 = 5;
                    }
                    mg5Var.n1(d1cVar, G1, i2);
                } else {
                    VoIPService.getSharedInstance().editCallMember(tLObject, null, null, Integer.valueOf(d1cVar.volume), null, null);
                }
            }
            if (this.r == 0.0d) {
                num = 1;
            }
            sa9 sa9Var = this.a;
            if ((sa9Var.getTag() == null && num != null) || (sa9Var.getTag() != null && num == null)) {
                if (this.r == 0.0d) {
                    i = 17;
                } else {
                    i = 34;
                }
                pa9 pa9Var = this.d;
                pa9Var.L(i);
                if (this.r != 0.0d) {
                    i3 = 17;
                }
                pa9Var.I(i3);
                pa9Var.start();
                sa9Var.setTag(num);
            }
        }
    }

    public final boolean b(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f = motionEvent.getX();
            this.h = motionEvent.getY();
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            if (motionEvent.getAction() == 2) {
                if (!this.e) {
                    ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
                    if (Math.abs(motionEvent.getY() - this.h) <= viewConfiguration.getScaledTouchSlop() && Math.abs(motionEvent.getX() - this.f) > viewConfiguration.getScaledTouchSlop()) {
                        this.e = true;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        if (motionEvent.getY() >= 0.0f && motionEvent.getY() <= getMeasuredHeight()) {
                            int x = (int) motionEvent.getX();
                            this.n = x;
                            if (x < 0) {
                                this.n = 0;
                            } else if (x > getMeasuredWidth()) {
                                this.n = getMeasuredWidth();
                            }
                            this.N = true;
                            invalidate();
                            return true;
                        }
                    }
                } else if (this.N) {
                    int x2 = (int) motionEvent.getX();
                    this.n = x2;
                    if (x2 < 0) {
                        this.n = 0;
                    } else if (x2 > getMeasuredWidth()) {
                        this.n = getMeasuredWidth();
                    }
                    a(this.n / getMeasuredWidth(), false);
                    invalidate();
                    return true;
                }
            }
        } else {
            this.e = false;
            if (motionEvent.getAction() == 1) {
                if (Math.abs(motionEvent.getY() - this.h) < ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
                    int x3 = (int) motionEvent.getX();
                    this.n = x3;
                    if (x3 < 0) {
                        this.n = 0;
                    } else if (x3 > getMeasuredWidth()) {
                        this.n = getMeasuredWidth();
                    }
                    this.N = true;
                }
            }
            if (this.N) {
                if (motionEvent.getAction() == 1) {
                    a(this.n / getMeasuredWidth(), true);
                }
                this.N = false;
                invalidate();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        float M;
        int i2;
        int i3;
        kg5 kg5Var = this;
        int i4 = kg5Var.I;
        double d = kg5Var.r;
        if (d < 0.25d) {
            i = -3385513;
            kg5Var.I = -3385513;
        } else if (d > 0.25d && d < 0.5d) {
            i = -3562181;
            kg5Var.I = -3562181;
        } else if (d >= 0.5d && d <= 0.75d) {
            i = -11027349;
            kg5Var.I = -11027349;
        } else {
            i = -11688225;
            kg5Var.I = -11688225;
        }
        float f2 = 0.0f;
        float f3 = 1.0f;
        if (i4 == 0) {
            kg5Var.K = 1.0f;
        } else {
            i = nm.U0(kg5Var.K, 1.0f, kg5Var.J, i4);
            if (i4 != kg5Var.I) {
                kg5Var.K = 0.0f;
                kg5Var.J = i;
            }
        }
        Paint paint = kg5Var.s;
        paint.setColor(i);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - kg5Var.L;
        if (j > 17) {
            j = 17;
        }
        kg5Var.L = elapsedRealtime;
        float f4 = kg5Var.K;
        if (f4 < 1.0f) {
            float f5 = (((float) j) / 200.0f) + f4;
            kg5Var.K = f5;
            if (f5 > 1.0f) {
                kg5Var.K = 1.0f;
            } else {
                kg5Var.invalidate();
            }
        }
        kg5Var.x.reset();
        float f6 = 6.0f;
        float M2 = nm.M(6.0f);
        float[] fArr = kg5Var.y;
        fArr[7] = M2;
        fArr[6] = M2;
        int i5 = 1;
        fArr[1] = M2;
        int i6 = 0;
        fArr[0] = M2;
        if (kg5Var.n < nm.M(12.0f)) {
            f = Math.max(0.0f, (kg5Var.n - nm.M(6.0f)) / nm.M(6.0f));
        } else {
            f = 1.0f;
        }
        float M3 = nm.M(6.0f) * f;
        fArr[5] = M3;
        fArr[4] = M3;
        fArr[3] = M3;
        fArr[2] = M3;
        RectF rectF = kg5Var.H;
        rectF.set(0.0f, 0.0f, kg5Var.n, kg5Var.getMeasuredHeight());
        kg5Var.x.addRoundRect(rectF, fArr, Path.Direction.CW);
        kg5Var.x.close();
        Canvas canvas2 = canvas;
        canvas2.drawPath(kg5Var.x, paint);
        int H = (int) (pe2.H(kg5Var.c) / 100.0d);
        sa9 sa9Var = kg5Var.a;
        int M4 = nm.M(5.0f) + (sa9Var.getMeasuredWidth() / 2) + sa9Var.getLeft();
        int measuredHeight = (sa9Var.getMeasuredHeight() / 2) + sa9Var.getTop();
        int i7 = 0;
        while (true) {
            float[] fArr2 = kg5Var.M;
            if (i7 < fArr2.length) {
                if (i7 == 0) {
                    M = nm.M(f6);
                    i3 = i6;
                } else {
                    if (i7 == i5) {
                        M = nm.M(10.0f);
                        i2 = 50;
                    } else {
                        M = nm.M(14.0f);
                        i2 = 150;
                    }
                    i3 = i2;
                }
                float f7 = f2;
                float f8 = fArr2[i7];
                float M5 = (f3 - f8) * nm.M(2.0f);
                float f9 = f3;
                Paint paint2 = kg5Var.w;
                paint2.setAlpha((int) (255.0f * f8));
                float f10 = M4;
                float f11 = measuredHeight;
                rectF.set((f10 - M) + M5, (f11 - M) + M5, (f10 + M) - M5, (f11 + M) - M5);
                canvas2.drawArc(rectF, -50.0f, 100.0f, false, paint2);
                if (H > i3) {
                    float f12 = fArr2[i7];
                    if (f12 < f9) {
                        float f13 = (((float) j) / 180.0f) + f12;
                        fArr2[i7] = f13;
                        if (f13 > f9) {
                            fArr2[i7] = f9;
                        }
                        invalidate();
                    }
                } else {
                    float f14 = fArr2[i7];
                    if (f14 > f7) {
                        float f15 = f14 - (((float) j) / 180.0f);
                        fArr2[i7] = f15;
                        if (f15 < f7) {
                            fArr2[i7] = f7;
                        }
                        invalidate();
                    }
                }
                i7++;
                kg5Var = this;
                canvas2 = canvas;
                f2 = f7;
                f3 = f9;
                f6 = 6.0f;
                i5 = 1;
                i6 = 0;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return b(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
        this.n = (int) (View.MeasureSpec.getSize(i) * this.r);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return b(motionEvent);
    }
}
