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
public final class jr extends r99 {
    public final byte c;
    public final Object d;

    public jr(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(ec2 ec2Var, int i, boolean z) {
        int i2;
        ArrayList arrayList;
        CharSequence charSequence;
        int lineTop;
        float p;
        w57 w57Var;
        int lineTop2;
        if (ec2Var != null) {
            lc2 lc2Var = ec2Var.vb;
            y57 messageObject = ec2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    ec2Var.V2(true);
                    pn9 pn9Var = messageObject.y2;
                    ArrayList arrayList2 = pn9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) pn9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((apb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((apb) arrayList2.get(size)).getY() + ec2Var.u0;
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
                    if (!TextUtils.isEmpty(messageObject.z) && (w57Var = ec2Var.m3) != null) {
                        i2 = (int) ec2Var.t3;
                        charSequence = messageObject.z;
                        arrayList = w57Var.e;
                    } else {
                        ec2Var.V2(true);
                        int i3 = ec2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        if (ec2Var.v1) {
                            i2 = ck9.w(10.0f, ec2Var.W1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            v57 v57Var = (v57) arrayList.get(i4);
                            StaticLayout staticLayout = v57Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = v57Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    p = i2 + ((int) (v57Var.p(arrayList, lc2Var) + v57Var.f + v57Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - v57Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    p = lineTop + v57Var.p(arrayList, lc2Var) + i2 + v57Var.f;
                                }
                                return (int) p;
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
                a67 a67Var = ((t67) obj).r;
                if (a67Var == null) {
                    return 0;
                }
                return a67Var.f.size();
            default:
                return ((f68) obj).f.size();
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
    public final void t(defpackage.na9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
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
                mrVar.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
                linearLayout.addView(mrVar, que.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(pqb.w0(null, pqb.G6, false));
                linearLayout.addView(textView, que.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, gl.M(0.5f)));
                paint2.setColor(-1);
                return new na9(linearLayout);
            case 1:
                kb0 kb0Var = (kb0) obj;
                return new na9(new lb0(kb0Var.k3, kb0Var.getContext()));
            case 2:
                return new na9(new i81((l81) obj, viewGroup.getContext()));
            case 3:
                return new na9(((i62) obj).w);
            case 4:
                return new na9(new sb((byte) 7, ((c82) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                t67 t67Var = (t67) obj;
                z67 z67Var = t67Var.d0;
                r67 r67Var = new r67(this, context2, z67Var.x, t67Var.K, z67Var.G);
                r67Var.setClipChildren(false);
                r67Var.setClipToPadding(false);
                r67Var.setDelegate(new s67(this));
                return new na9(r67Var);
            default:
                s76 s76Var = new s76(viewGroup.getContext(), null);
                s76Var.setGravity(17);
                s76Var.setTypeface(gl.o());
                s76Var.setTextSize(1, 14.0f);
                s76Var.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
                s76Var.setEllipsize(TextUtils.TruncateAt.END);
                s76Var.setSingleLine();
                s76Var.setMaxLines(1);
                s76Var.setLayoutParams(new z99(-2, gl.M(28.0f)));
                g1f.b(s76Var, 0.075f, 1.4f);
                return new na9(s76Var);
        }
    }

    @Override
    public final void y(na9 na9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] f;
        switch (this.c) {
            case 5:
                t67 t67Var = (t67) this.d;
                n67 n67Var = t67Var.e;
                z67 z67Var = t67Var.d0;
                if (t67Var.r != null && (i = t67Var.a) != 1) {
                    View view = na9Var.a;
                    if (view instanceof ec2) {
                        ec2 ec2Var = (ec2) view;
                        if (i == 0) {
                            t57 c = t67Var.c(ec2Var.getMessageObject());
                            if (c == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ec2Var.setDrawSelectionBackground(z);
                            if (c == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            ec2Var.o3(true, z2, false);
                            c67 c67Var = z67Var.d;
                            if (!c67Var.i && c67Var.d != null && t67Var.d(ec2Var)) {
                                y57 messageObject = ec2Var.getMessageObject();
                                c67 c67Var2 = z67Var.d;
                                ru1 ru1Var = c67Var2.d;
                                if (ru1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = c67Var2.e) < 0 || c67Var2.f <= i2)) {
                                    String str = ru1Var.i;
                                    if (str == null) {
                                        f = null;
                                    } else {
                                        f = tn9.f(messageObject, str, ru1Var.o);
                                    }
                                    c67 c67Var3 = z67Var.d;
                                    if (f != null) {
                                        c67Var3.e = f[0];
                                        c67Var3.f = f[1];
                                    } else {
                                        c67Var3.e = 0;
                                        c67Var3.f = Math.min(ce7.s1(z67Var.x).l4.V1.f(), ru1.d(messageObject));
                                    }
                                }
                            }
                            c67 c67Var4 = z67Var.d;
                            if (!c67Var4.i && c67Var4.d != null && c67Var4.e >= 0 && t67Var.d(ec2Var) && !n67Var.w()) {
                                c67 c67Var5 = z67Var.d;
                                n67Var.Z(ec2Var, c67Var5.e, c67Var5.f);
                                if (t67Var.c0) {
                                    t67Var.M = D(ec2Var, z67Var.d.e, false);
                                    t67Var.N = D(ec2Var, z67Var.d.f, true);
                                    t67Var.O = true;
                                    t67Var.c0 = false;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        ec2Var.setDrawSelectionBackground(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void E(na9 na9Var, int i) {
    }

    private final void F(na9 na9Var, int i) {
    }
}
