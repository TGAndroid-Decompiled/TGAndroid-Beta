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
import org.telegram.tgnet.TLRPC;
public final class hg5 extends FrameLayout {
    public final RectF E;
    public int F;
    public int G;
    public float H;
    public long I;
    public final float[] J;
    public boolean K;
    public final jg5 L;
    public final fd9 a;
    public final TextView b;
    public final TLRPC.GroupCallParticipant c;
    public final cd9 d;
    public boolean e;
    public float f;
    public float h;
    public int n;
    public double r;
    public final Paint s;
    public final Paint w;
    private Path x;
    public final float[] y;

    public hg5(jg5 jg5Var, Context context, TLRPC.GroupCallParticipant groupCallParticipant) {
        super(context);
        Integer num;
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        this.L = jg5Var;
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.E = new RectF();
        this.J = new float[3];
        setWillNotDraw(false);
        this.c = groupCallParticipant;
        this.r = bf2.H(groupCallParticipant) / 20000.0f;
        this.H = 1.0f;
        setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        cd9 cd9Var = new cd9(2131624203, bm.M(24.0f), bm.M(24.0f), true, null);
        this.d = cd9Var;
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(cd9Var);
        if (this.r == 0.0d) {
            num = 1;
        } else {
            num = null;
        }
        imageView.setTag(num);
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView((View) imageView, o6f.d(-2, 40.0f, i | 16, 0.0f, 0.0f, 0.0f, 0.0f));
        if (this.r == 0.0d) {
            i2 = 17;
        } else {
            i2 = 34;
        }
        cd9Var.L(i2);
        cd9Var.J(cd9Var.f - 1, false, true);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        r1c.X(textView, p0c.Qg, null);
        textView.setTextSize(1, 16.0f);
        double H = bf2.H(groupCallParticipant) / 100.0d;
        Locale locale = Locale.US;
        double max = H > 0.0d ? Math.max(H, 1.0d) : 0.0d;
        textView.setText(((int) max) + "%");
        if (wi6.a0) {
            M = 0;
        } else {
            M = bm.M(43.0f);
        }
        if (wi6.a0) {
            i3 = bm.M(43.0f);
        } else {
            i3 = 0;
        }
        textView.setPadding(M, 0, i3, 0);
        addView(textView, o6f.e(-2, -2, (wi6.a0 ? 5 : 3) | 16));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(1.5f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(-1);
        int H2 = (int) (bf2.H(groupCallParticipant) / 100.0d);
        int i5 = 0;
        while (true) {
            float[] fArr = this.J;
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
        TLObject M0;
        int i2;
        if (VoIPService.getSharedInstance() != null) {
            this.r = d;
            TLRPC.GroupCallParticipant groupCallParticipant = this.c;
            groupCallParticipant.volume = (int) (d * 20000.0d);
            int i3 = 0;
            groupCallParticipant.volume_by_admin = false;
            groupCallParticipant.flags |= 128;
            double H = bf2.H(groupCallParticipant) / 100.0d;
            Locale locale = Locale.US;
            if (H > 0.0d) {
                d2 = Math.max(H, 1.0d);
            } else {
                d2 = 0.0d;
            }
            this.b.setText(((int) d2) + "%");
            VoIPService.getSharedInstance().setParticipantVolume(groupCallParticipant, groupCallParticipant.volume);
            Integer num = null;
            if (z) {
                long F1 = fc7.F1(groupCallParticipant.peer);
                int i4 = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
                jg5 jg5Var = this.L;
                k5 k5Var = jg5Var.j1;
                if (i4 > 0) {
                    M0 = pk7.u1(k5Var.a).Z1(Long.valueOf(F1));
                } else {
                    M0 = pk7.u1(k5Var.a).M0(Long.valueOf(-F1));
                }
                TLObject tLObject = M0;
                if (groupCallParticipant.volume == 0) {
                    mf5 mf5Var = jg5Var.Q4;
                    if (mf5Var != null) {
                        mf5Var.dismiss();
                        jg5Var.Q4 = null;
                    }
                    jg5Var.P0(true);
                    if (jg5Var.C0()) {
                        i2 = 0;
                    } else {
                        i2 = 5;
                    }
                    jg5Var.n1(groupCallParticipant, F1, i2);
                } else {
                    VoIPService.getSharedInstance().editCallMember(tLObject, null, null, Integer.valueOf(groupCallParticipant.volume), null, null);
                }
            }
            if (this.r == 0.0d) {
                num = 1;
            }
            fd9 fd9Var = this.a;
            if ((fd9Var.getTag() == null && num != null) || (fd9Var.getTag() != null && num == null)) {
                if (this.r == 0.0d) {
                    i = 17;
                } else {
                    i = 34;
                }
                cd9 cd9Var = this.d;
                cd9Var.L(i);
                if (this.r != 0.0d) {
                    i3 = 17;
                }
                cd9Var.I(i3);
                cd9Var.start();
                fd9Var.setTag(num);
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
                            this.K = true;
                            invalidate();
                            return true;
                        }
                    }
                } else if (this.K) {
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
                    this.K = true;
                }
            }
            if (this.K) {
                if (motionEvent.getAction() == 1) {
                    a(this.n / getMeasuredWidth(), true);
                }
                this.K = false;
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
        hg5 hg5Var = this;
        int i4 = hg5Var.F;
        double d = hg5Var.r;
        if (d < 0.25d) {
            i = -3385513;
            hg5Var.F = -3385513;
        } else if (d > 0.25d && d < 0.5d) {
            i = -3562181;
            hg5Var.F = -3562181;
        } else if (d >= 0.5d && d <= 0.75d) {
            i = -11027349;
            hg5Var.F = -11027349;
        } else {
            i = -11688225;
            hg5Var.F = -11688225;
        }
        float f2 = 0.0f;
        float f3 = 1.0f;
        if (i4 == 0) {
            hg5Var.H = 1.0f;
        } else {
            i = bm.U0(hg5Var.H, 1.0f, hg5Var.G, i4);
            if (i4 != hg5Var.F) {
                hg5Var.H = 0.0f;
                hg5Var.G = i;
            }
        }
        Paint paint = hg5Var.s;
        paint.setColor(i);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - hg5Var.I;
        if (j > 17) {
            j = 17;
        }
        hg5Var.I = elapsedRealtime;
        float f4 = hg5Var.H;
        if (f4 < 1.0f) {
            float f5 = (((float) j) / 200.0f) + f4;
            hg5Var.H = f5;
            if (f5 > 1.0f) {
                hg5Var.H = 1.0f;
            } else {
                hg5Var.invalidate();
            }
        }
        hg5Var.x.reset();
        float f6 = 6.0f;
        float M2 = bm.M(6.0f);
        float[] fArr = hg5Var.y;
        fArr[7] = M2;
        fArr[6] = M2;
        int i5 = 1;
        fArr[1] = M2;
        int i6 = 0;
        fArr[0] = M2;
        if (hg5Var.n < bm.M(12.0f)) {
            f = Math.max(0.0f, (hg5Var.n - bm.M(6.0f)) / bm.M(6.0f));
        } else {
            f = 1.0f;
        }
        float M3 = bm.M(6.0f) * f;
        fArr[5] = M3;
        fArr[4] = M3;
        fArr[3] = M3;
        fArr[2] = M3;
        RectF rectF = hg5Var.E;
        rectF.set(0.0f, 0.0f, hg5Var.n, hg5Var.getMeasuredHeight());
        hg5Var.x.addRoundRect(rectF, fArr, Path.Direction.CW);
        hg5Var.x.close();
        Canvas canvas2 = canvas;
        canvas2.drawPath(hg5Var.x, paint);
        int H = (int) (bf2.H(hg5Var.c) / 100.0d);
        fd9 fd9Var = hg5Var.a;
        int M4 = bm.M(5.0f) + (fd9Var.getMeasuredWidth() / 2) + fd9Var.getLeft();
        int measuredHeight = (fd9Var.getMeasuredHeight() / 2) + fd9Var.getTop();
        int i7 = 0;
        while (true) {
            float[] fArr2 = hg5Var.J;
            if (i7 < fArr2.length) {
                if (i7 == 0) {
                    M = bm.M(f6);
                    i3 = i6;
                } else {
                    if (i7 == i5) {
                        M = bm.M(10.0f);
                        i2 = 50;
                    } else {
                        M = bm.M(14.0f);
                        i2 = 150;
                    }
                    i3 = i2;
                }
                float f7 = f2;
                float f8 = fArr2[i7];
                float M5 = (f3 - f8) * bm.M(2.0f);
                float f9 = f3;
                Paint paint2 = hg5Var.w;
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
                hg5Var = this;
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
        this.n = (int) (View.MeasureSpec.getSize(i) * this.r);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return b(motionEvent);
    }
}
