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
public final class bb5 extends FrameLayout {
    public final RectF E;
    public int F;
    public int G;
    public float H;
    public long I;
    public final float[] J;
    public boolean K;
    public final db5 L;
    public final t49 a;
    public final TextView b;
    public final TLRPC.GroupCallParticipant c;
    public final q49 d;
    public boolean e;
    public float f;
    public float h;
    public int n;
    public double r;
    public final Paint s;
    public final Paint w;
    private Path x;
    public final float[] y;

    public bb5(db5 db5Var, Context context, TLRPC.GroupCallParticipant groupCallParticipant) {
        super(context);
        Integer num;
        int i;
        int i2;
        int L;
        int i3;
        int i4;
        this.L = db5Var;
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.E = new RectF();
        this.J = new float[3];
        setWillNotDraw(false);
        this.c = groupCallParticipant;
        this.r = de2.H(groupCallParticipant) / 20000.0f;
        this.H = 1.0f;
        setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        q49 q49Var = new q49(2131624199, hm.L(24.0f), hm.L(24.0f), true, null);
        this.d = q49Var;
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(q49Var);
        if (this.r == 0.0d) {
            num = 1;
        } else {
            num = null;
        }
        imageView.setTag(num);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView((View) imageView, dve.d(-2, 40.0f, i | 16, 0.0f, 0.0f, 0.0f, 0.0f));
        if (this.r == 0.0d) {
            i2 = 17;
        } else {
            i2 = 34;
        }
        q49Var.K(i2);
        q49Var.I(q49Var.f - 1, false, true);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        asb.X(textView, brb.Yg, null);
        textView.setTextSize(1, 16.0f);
        double H = de2.H(groupCallParticipant) / 100.0d;
        Locale locale = Locale.US;
        double max = H > 0.0d ? Math.max(H, 1.0d) : 0.0d;
        textView.setText(((int) max) + "%");
        if (nd6.a0) {
            L = 0;
        } else {
            L = hm.L(43.0f);
        }
        if (nd6.a0) {
            i3 = hm.L(43.0f);
        } else {
            i3 = 0;
        }
        textView.setPadding(L, 0, i3, 0);
        addView(textView, dve.e(-2, -2, (nd6.a0 ? 5 : 3) | 16));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hm.L(1.5f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(-1);
        int H2 = (int) (de2.H(groupCallParticipant) / 100.0d);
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
        TLObject N0;
        int i2;
        if (VoIPService.getSharedInstance() != null) {
            this.r = d;
            TLRPC.GroupCallParticipant groupCallParticipant = this.c;
            groupCallParticipant.volume = (int) (d * 20000.0d);
            int i3 = 0;
            groupCallParticipant.volume_by_admin = false;
            groupCallParticipant.flags |= 128;
            double H = de2.H(groupCallParticipant) / 100.0d;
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
                long B1 = s67.B1(groupCallParticipant.peer);
                int i4 = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
                db5 db5Var = this.L;
                k5 k5Var = db5Var.n1;
                if (i4 > 0) {
                    N0 = ye7.t1(k5Var.a).Y1(Long.valueOf(B1));
                } else {
                    N0 = ye7.t1(k5Var.a).N0(Long.valueOf(-B1));
                }
                TLObject tLObject = N0;
                if (groupCallParticipant.volume == 0) {
                    ga5 ga5Var = db5Var.U4;
                    if (ga5Var != null) {
                        ga5Var.dismiss();
                        db5Var.U4 = null;
                    }
                    db5Var.U0(true);
                    if (db5Var.H0()) {
                        i2 = 0;
                    } else {
                        i2 = 5;
                    }
                    db5Var.s1(groupCallParticipant, B1, i2);
                } else {
                    VoIPService.getSharedInstance().editCallMember(tLObject, null, null, Integer.valueOf(groupCallParticipant.volume), null, null);
                }
            }
            if (this.r == 0.0d) {
                num = 1;
            }
            t49 t49Var = this.a;
            if ((t49Var.getTag() == null && num != null) || (t49Var.getTag() != null && num == null)) {
                if (this.r == 0.0d) {
                    i = 17;
                } else {
                    i = 34;
                }
                q49 q49Var = this.d;
                q49Var.K(i);
                if (this.r != 0.0d) {
                    i3 = 17;
                }
                q49Var.H(i3);
                q49Var.start();
                t49Var.setTag(num);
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
        float L;
        int i2;
        int i3;
        bb5 bb5Var = this;
        int i4 = bb5Var.F;
        double d = bb5Var.r;
        if (d < 0.25d) {
            i = -3385513;
            bb5Var.F = -3385513;
        } else if (d > 0.25d && d < 0.5d) {
            i = -3562181;
            bb5Var.F = -3562181;
        } else if (d >= 0.5d && d <= 0.75d) {
            i = -11027349;
            bb5Var.F = -11027349;
        } else {
            i = -11688225;
            bb5Var.F = -11688225;
        }
        float f2 = 0.0f;
        float f3 = 1.0f;
        if (i4 == 0) {
            bb5Var.H = 1.0f;
        } else {
            i = hm.R0(bb5Var.H, 1.0f, bb5Var.G, i4);
            if (i4 != bb5Var.F) {
                bb5Var.H = 0.0f;
                bb5Var.G = i;
            }
        }
        Paint paint = bb5Var.s;
        paint.setColor(i);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - bb5Var.I;
        if (j > 17) {
            j = 17;
        }
        bb5Var.I = elapsedRealtime;
        float f4 = bb5Var.H;
        if (f4 < 1.0f) {
            float f5 = (((float) j) / 200.0f) + f4;
            bb5Var.H = f5;
            if (f5 > 1.0f) {
                bb5Var.H = 1.0f;
            } else {
                bb5Var.invalidate();
            }
        }
        bb5Var.x.reset();
        float f6 = 6.0f;
        float L2 = hm.L(6.0f);
        float[] fArr = bb5Var.y;
        fArr[7] = L2;
        fArr[6] = L2;
        int i5 = 1;
        fArr[1] = L2;
        int i6 = 0;
        fArr[0] = L2;
        if (bb5Var.n < hm.L(12.0f)) {
            f = Math.max(0.0f, (bb5Var.n - hm.L(6.0f)) / hm.L(6.0f));
        } else {
            f = 1.0f;
        }
        float L3 = hm.L(6.0f) * f;
        fArr[5] = L3;
        fArr[4] = L3;
        fArr[3] = L3;
        fArr[2] = L3;
        RectF rectF = bb5Var.E;
        rectF.set(0.0f, 0.0f, bb5Var.n, bb5Var.getMeasuredHeight());
        bb5Var.x.addRoundRect(rectF, fArr, Path.Direction.CW);
        bb5Var.x.close();
        Canvas canvas2 = canvas;
        canvas2.drawPath(bb5Var.x, paint);
        int H = (int) (de2.H(bb5Var.c) / 100.0d);
        t49 t49Var = bb5Var.a;
        int L4 = hm.L(5.0f) + (t49Var.getMeasuredWidth() / 2) + t49Var.getLeft();
        int measuredHeight = (t49Var.getMeasuredHeight() / 2) + t49Var.getTop();
        int i7 = 0;
        while (true) {
            float[] fArr2 = bb5Var.J;
            if (i7 < fArr2.length) {
                if (i7 == 0) {
                    L = hm.L(f6);
                    i3 = i6;
                } else {
                    if (i7 == i5) {
                        L = hm.L(10.0f);
                        i2 = 50;
                    } else {
                        L = hm.L(14.0f);
                        i2 = 150;
                    }
                    i3 = i2;
                }
                float f7 = f2;
                float f8 = fArr2[i7];
                float L5 = (f3 - f8) * hm.L(2.0f);
                float f9 = f3;
                Paint paint2 = bb5Var.w;
                paint2.setAlpha((int) (255.0f * f8));
                float f10 = L4;
                float f11 = measuredHeight;
                rectF.set((f10 - L) + L5, (f11 - L) + L5, (f10 + L) - L5, (f11 + L) - L5);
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
                bb5Var = this;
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824));
        this.n = (int) (View.MeasureSpec.getSize(i) * this.r);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return b(motionEvent);
    }
}
