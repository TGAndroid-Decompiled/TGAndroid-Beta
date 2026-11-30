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
public final class jr extends xa9 {
    public final byte c;
    public final Object d;

    public jr(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(fc2 fc2Var, int i, boolean z) {
        int i2;
        ArrayList arrayList;
        CharSequence charSequence;
        int lineTop;
        float r;
        y67 y67Var;
        int lineTop2;
        if (fc2Var != null) {
            mc2 mc2Var = fc2Var.vb;
            a77 messageObject = fc2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    fc2Var.V2(true);
                    wo9 wo9Var = messageObject.y2;
                    ArrayList arrayList2 = wo9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) wo9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((iqb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((iqb) arrayList2.get(size)).getY() + fc2Var.u0;
                                if (z) {
                                    lineTop2 = a.getLineBottom(lineForOffset);
                                } else {
                                    lineTop2 = a.getLineTop(lineForOffset);
                                }
                                return y + lineTop2;
                            }
                        }
                    }
                } else if (messageObject.c1() == 0) {
                    if (!TextUtils.isEmpty(messageObject.z) && (y67Var = fc2Var.m3) != null) {
                        i2 = (int) fc2Var.t3;
                        charSequence = messageObject.z;
                        arrayList = y67Var.e;
                    } else {
                        fc2Var.V2(true);
                        int i3 = fc2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        if (fc2Var.v1) {
                            i2 = jl9.v(10.0f, fc2Var.W1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            x67 x67Var = (x67) arrayList.get(i4);
                            StaticLayout staticLayout = x67Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = x67Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    r = i2 + ((int) (x67Var.r(arrayList, mc2Var) + x67Var.f + x67Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - x67Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    r = lineTop + x67Var.r(arrayList, mc2Var) + i2 + x67Var.f;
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
                return ((or) obj).f3.size();
            case 1:
                return ((kb0) obj).f3.size() + 1;
            case 2:
                return ((l81) obj).L;
            case 3:
            case 4:
                return 1;
            case 5:
                c77 c77Var = ((v77) obj).r;
                if (c77Var == null) {
                    return 0;
                }
                return c77Var.f.size();
            default:
                return ((m78) obj).f.size();
        }
    }

    @Override
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                ArrayList arrayList = ((kb0) obj).f3;
                if (i >= arrayList.size()) {
                    return 1L;
                }
                return ((jb0) arrayList.get(i)).a;
            case 2:
                l81 l81Var = (l81) obj;
                return ((l81Var.J - (i / 12)) * 100) + (l81Var.K - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 1:
                if (i < ((kb0) this.d).f3.size()) {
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
    public final void t(defpackage.ub9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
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
                mr mrVar = new mr(context);
                linearLayout.c = mrVar;
                mrVar.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
                linearLayout.addView(mrVar, rwe.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(xrb.w0(null, xrb.G6, false));
                linearLayout.addView(textView, rwe.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, hl.M(0.5f)));
                paint2.setColor(-1);
                return new ub9(linearLayout);
            case 1:
                kb0 kb0Var = (kb0) obj;
                return new ub9(new lb0(kb0Var.k3, kb0Var.getContext()));
            case 2:
                return new ub9(new i81((l81) obj, viewGroup.getContext()));
            case 3:
                return new ub9(((j62) obj).w);
            case 4:
                return new ub9(new tb((byte) 7, ((d82) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                v77 v77Var = (v77) obj;
                b87 b87Var = v77Var.d0;
                t77 t77Var = new t77(this, context2, b87Var.x, v77Var.K, b87Var.G);
                t77Var.setClipChildren(false);
                t77Var.setClipToPadding(false);
                t77Var.setDelegate(new u77(this));
                return new ub9(t77Var);
            default:
                v86 v86Var = new v86(viewGroup.getContext(), null);
                v86Var.setGravity(17);
                v86Var.setTypeface(hl.o());
                v86Var.setTextSize(1, 14.0f);
                v86Var.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
                v86Var.setEllipsize(TextUtils.TruncateAt.END);
                v86Var.setSingleLine();
                v86Var.setMaxLines(1);
                v86Var.setLayoutParams(new gb9(-2, hl.M(28.0f)));
                c3f.b(v86Var, 0.075f, 1.4f);
                return new ub9(v86Var);
        }
    }

    @Override
    public final void y(ub9 ub9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] f;
        switch (this.c) {
            case 5:
                v77 v77Var = (v77) this.d;
                p77 p77Var = v77Var.e;
                b87 b87Var = v77Var.d0;
                if (v77Var.r != null && (i = v77Var.a) != 1) {
                    View view = ub9Var.a;
                    if (view instanceof fc2) {
                        fc2 fc2Var = (fc2) view;
                        if (i == 0) {
                            v67 c = v77Var.c(fc2Var.getMessageObject());
                            if (c == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            fc2Var.setDrawSelectionBackground(z);
                            if (c == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            fc2Var.o3(true, z2, false);
                            e77 e77Var = b87Var.d;
                            if (!e77Var.i && e77Var.d != null && v77Var.d(fc2Var)) {
                                a77 messageObject = fc2Var.getMessageObject();
                                e77 e77Var2 = b87Var.d;
                                ru1 ru1Var = e77Var2.d;
                                if (ru1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = e77Var2.e) < 0 || e77Var2.f <= i2)) {
                                    String str = ru1Var.i;
                                    if (str == null) {
                                        f = null;
                                    } else {
                                        f = ap9.f(messageObject, str, ru1Var.o);
                                    }
                                    e77 e77Var3 = b87Var.d;
                                    if (f != null) {
                                        e77Var3.e = f[0];
                                        e77Var3.f = f[1];
                                    } else {
                                        e77Var3.e = 0;
                                        e77Var3.f = Math.min(ef7.s1(b87Var.x).l4.W1.f(), ru1.d(messageObject));
                                    }
                                }
                            }
                            e77 e77Var4 = b87Var.d;
                            if (!e77Var4.i && e77Var4.d != null && e77Var4.e >= 0 && v77Var.d(fc2Var) && !p77Var.w()) {
                                e77 e77Var5 = b87Var.d;
                                p77Var.Z(fc2Var, e77Var5.e, e77Var5.f);
                                if (v77Var.c0) {
                                    v77Var.M = D(fc2Var, b87Var.d.e, false);
                                    v77Var.N = D(fc2Var, b87Var.d.f, true);
                                    v77Var.O = true;
                                    v77Var.c0 = false;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        fc2Var.setDrawSelectionBackground(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void E(ub9 ub9Var, int i) {
    }

    private final void F(ub9 ub9Var, int i) {
    }
}
