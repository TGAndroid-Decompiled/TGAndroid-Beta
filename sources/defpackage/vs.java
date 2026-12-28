package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class vs extends of9 {
    public final byte c;
    public final Object d;

    public vs(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(od2 od2Var, int i, boolean z) {
        int i2;
        ArrayList arrayList;
        CharSequence charSequence;
        int lineTop;
        float r;
        ua7 ua7Var;
        int lineTop2;
        if (od2Var != null) {
            vd2 vd2Var = od2Var.Hb;
            xa7 messageObject = od2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.z2 != null) {
                    od2Var.h3(true);
                    ft9 ft9Var = messageObject.z2;
                    ArrayList arrayList2 = ft9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) ft9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((mhe) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((mhe) arrayList2.get(size)).getY() + od2Var.x0;
                                if (z) {
                                    lineTop2 = a.getLineBottom(lineForOffset);
                                } else {
                                    lineTop2 = a.getLineTop(lineForOffset);
                                }
                                return y + lineTop2;
                            }
                        }
                    }
                } else if (messageObject.h1() == 0) {
                    if (!TextUtils.isEmpty(messageObject.z) && (ua7Var = od2Var.s3) != null) {
                        i2 = (int) od2Var.z3;
                        charSequence = messageObject.z;
                        arrayList = ua7Var.f;
                    } else {
                        od2Var.h3(true);
                        int i3 = od2Var.x0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.C2;
                        if (od2Var.y1) {
                            i2 = g59.v(10.0f, od2Var.Z1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            ta7 ta7Var = (ta7) arrayList.get(i4);
                            StaticLayout staticLayout = ta7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = ta7Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    r = i2 + ((int) (ta7Var.r(arrayList, vd2Var) + ta7Var.f + ta7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - ta7Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    r = lineTop + ta7Var.r(arrayList, vd2Var) + i2 + ta7Var.f;
                                }
                                return (int) r;
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((at) obj).i3.size();
            case 1:
                return ((md0) obj).i3.size() + 1;
            case 2:
                return ((da1) obj).O;
            case 3:
            case 4:
                return 1;
            case 5:
                za7 za7Var = ((qb7) obj).r;
                if (za7Var == null) {
                    return 0;
                }
                return za7Var.f.size();
            default:
                return ((tc8) obj).f.size();
        }
    }

    @Override
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                ArrayList arrayList = ((md0) obj).i3;
                if (i >= arrayList.size()) {
                    return 1L;
                }
                return ((ld0) arrayList.get(i)).a;
            case 2:
                da1 da1Var = (da1) obj;
                return ((da1Var.M - (i / 12)) * 100) + (da1Var.N - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 1:
                if (i < ((md0) this.d).i3.size()) {
                    return 0;
                }
                return 1;
            case 5:
                return 0;
            default:
                return super.d(i);
        }
    }

    @Override
    public final void t(defpackage.kg9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vs.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                ?? linearLayout = new LinearLayout(context);
                Paint paint = new Paint(1);
                linearLayout.a = paint;
                Paint paint2 = new Paint(1);
                linearLayout.b = paint2;
                linearLayout.setOrientation(1);
                linearLayout.setWillNotDraw(false);
                ys ysVar = new ys(context);
                linearLayout.c = ysVar;
                ysVar.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
                linearLayout.addView(ysVar, nqh.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(aje.v0(null, aje.A6, false));
                linearLayout.addView(textView, nqh.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, nm.M(0.5f)));
                paint2.setColor(-1);
                return new kg9(linearLayout);
            case 1:
                md0 md0Var = (md0) obj;
                return new kg9(new nd0(md0Var.n3, md0Var.getContext()));
            case 2:
                return new kg9(new aa1((da1) obj, viewGroup.getContext()));
            case 3:
                return new kg9(((o72) obj).P);
            case 4:
                return new kg9(new ub((byte) 7, ((i92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                qb7 qb7Var = (qb7) obj;
                wb7 wb7Var = qb7Var.g0;
                pb7 pb7Var = new pb7(this, context2, wb7Var.x, qb7Var.N, wb7Var.J);
                pb7Var.setClipChildren(false);
                pb7Var.setClipToPadding(false);
                pb7Var.setDelegate(new mk4(this));
                return new kg9(pb7Var);
            default:
                kd6 kd6Var = new kd6(viewGroup.getContext(), null);
                kd6Var.setGravity(17);
                kd6Var.setTypeface(nm.o());
                kd6Var.setTextSize(1, 14.0f);
                kd6Var.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
                kd6Var.setEllipsize(TextUtils.TruncateAt.END);
                kd6Var.setSingleLine();
                kd6Var.setMaxLines(1);
                kd6Var.setLayoutParams(new wf9(-2, nm.M(28.0f)));
                cxh.b(kd6Var, 0.075f, 1.4f);
                return new kg9(kd6Var);
        }
    }

    @Override
    public final void y(kg9 kg9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] f;
        switch (this.c) {
            case 5:
                qb7 qb7Var = (qb7) this.d;
                lb7 lb7Var = qb7Var.e;
                wb7 wb7Var = qb7Var.g0;
                if (qb7Var.r != null && (i = qb7Var.a) != 1) {
                    View view = kg9Var.a;
                    if (view instanceof od2) {
                        od2 od2Var = (od2) view;
                        if (i == 0) {
                            ra7 c = qb7Var.c(od2Var.getMessageObject());
                            if (c == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            od2Var.setDrawSelectionBackground(z);
                            if (c == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            od2Var.B3(true, z2, false);
                            bb7 bb7Var = wb7Var.d;
                            if (!bb7Var.i && bb7Var.d != null && qb7Var.d(od2Var)) {
                                xa7 messageObject = od2Var.getMessageObject();
                                bb7 bb7Var2 = wb7Var.d;
                                pv1 pv1Var = bb7Var2.d;
                                if (pv1Var.m && messageObject != null && messageObject.z2 != null && ((i2 = bb7Var2.e) < 0 || bb7Var2.f <= i2)) {
                                    String str = pv1Var.i;
                                    if (str == null) {
                                        f = null;
                                    } else {
                                        f = jt9.f(messageObject, str, pv1Var.o);
                                    }
                                    bb7 bb7Var3 = wb7Var.d;
                                    if (f != null) {
                                        bb7Var3.e = f[0];
                                        bb7Var3.f = f[1];
                                    } else {
                                        bb7Var3.e = 0;
                                        bb7Var3.f = Math.min(gj7.w1(wb7Var.x).r4.d2.f(), pv1.d(messageObject));
                                    }
                                }
                            }
                            bb7 bb7Var4 = wb7Var.d;
                            if (!bb7Var4.i && bb7Var4.d != null && bb7Var4.e >= 0 && qb7Var.d(od2Var) && !lb7Var.w()) {
                                bb7 bb7Var5 = wb7Var.d;
                                lb7Var.Z(od2Var, bb7Var5.e, bb7Var5.f);
                                if (qb7Var.f0) {
                                    qb7Var.P = D(od2Var, wb7Var.d.e, false);
                                    qb7Var.Q = D(od2Var, wb7Var.d.f, true);
                                    qb7Var.R = true;
                                    qb7Var.f0 = false;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        od2Var.setDrawSelectionBackground(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void E(kg9 kg9Var, int i) {
    }

    private final void F(kg9 kg9Var, int i) {
    }
}
