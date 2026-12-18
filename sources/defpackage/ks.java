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
public final class ks extends gn9 {
    public final byte c;
    public final Object d;

    public ks(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(bf2 bf2Var, int i, boolean z) {
        int i2;
        ArrayList arrayList;
        CharSequence charSequence;
        int lineTop;
        float r;
        sg7 sg7Var;
        int lineTop2;
        if (bf2Var != null) {
            if2 if2Var = bf2Var.Hb;
            ug7 messageObject = bf2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    bf2Var.Y2(true);
                    d1a d1aVar = messageObject.y2;
                    ArrayList arrayList2 = d1aVar.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) d1aVar.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((u4c) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((u4c) arrayList2.get(size)).getY() + bf2Var.x0;
                                if (z) {
                                    lineTop2 = a.getLineBottom(lineForOffset);
                                } else {
                                    lineTop2 = a.getLineTop(lineForOffset);
                                }
                                return y + lineTop2;
                            }
                        }
                    }
                } else if (messageObject.d1() == 0) {
                    if (!TextUtils.isEmpty(messageObject.z) && (sg7Var = bf2Var.s3) != null) {
                        i2 = (int) bf2Var.z3;
                        charSequence = messageObject.z;
                        arrayList = sg7Var.f;
                    } else {
                        bf2Var.Y2(true);
                        int i3 = bf2Var.x0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        if (bf2Var.y1) {
                            i2 = le9.w(10.0f, bf2Var.Z1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            rg7 rg7Var = (rg7) arrayList.get(i4);
                            StaticLayout staticLayout = rg7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = rg7Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    r = i2 + ((int) (rg7Var.r(arrayList, if2Var) + rg7Var.f + rg7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - rg7Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    r = lineTop + rg7Var.r(arrayList, if2Var) + i2 + rg7Var.f;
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
                return ((ps) obj).j3.size();
            case 1:
                return ((ed0) obj).j3.size() + 1;
            case 2:
                return ((pa1) obj).O;
            case 3:
            case 4:
                return 1;
            case 5:
                wg7 wg7Var = ((ph7) obj).r;
                if (wg7Var == null) {
                    return 0;
                }
                return wg7Var.f.size();
            default:
                return ((pj8) obj).f.size();
        }
    }

    @Override
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                ArrayList arrayList = ((ed0) obj).j3;
                if (i >= arrayList.size()) {
                    return 1L;
                }
                return ((dd0) arrayList.get(i)).a;
            case 2:
                pa1 pa1Var = (pa1) obj;
                return ((pa1Var.M - (i / 12)) * 100) + (pa1Var.N - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 1:
                if (i < ((ed0) this.d).j3.size()) {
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
    public final void t(defpackage.co9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ks.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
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
                ns nsVar = new ns(context);
                linearLayout.c = nsVar;
                nsVar.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
                linearLayout.addView(nsVar, zdf.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(j6c.v0(null, j6c.A6, false));
                linearLayout.addView(textView, zdf.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, cm.M(0.5f)));
                paint2.setColor(-1);
                return new co9(linearLayout);
            case 1:
                ed0 ed0Var = (ed0) obj;
                return new co9(new fd0(ed0Var.o3, ed0Var.getContext()));
            case 2:
                return new co9(new ma1((pa1) obj, viewGroup.getContext()));
            case 3:
                return new co9(((y82) obj).P);
            case 4:
                return new co9(new wb((byte) 7, ((ua2) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                ph7 ph7Var = (ph7) obj;
                vh7 vh7Var = ph7Var.g0;
                nh7 nh7Var = new nh7(this, context2, vh7Var.x, ph7Var.N, vh7Var.J);
                nh7Var.setClipChildren(false);
                nh7Var.setClipToPadding(false);
                nh7Var.setDelegate(new oh7(this));
                return new co9(nh7Var);
            default:
                mi6 mi6Var = new mi6(viewGroup.getContext(), null);
                mi6Var.setGravity(17);
                mi6Var.setTypeface(cm.o());
                mi6Var.setTextSize(1, 14.0f);
                mi6Var.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
                mi6Var.setEllipsize(TextUtils.TruncateAt.END);
                mi6Var.setSingleLine();
                mi6Var.setMaxLines(1);
                mi6Var.setLayoutParams(new on9(-2, cm.M(28.0f)));
                nkf.b(mi6Var, 0.075f, 1.4f);
                return new co9(mi6Var);
        }
    }

    @Override
    public final void y(co9 co9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] f;
        switch (this.c) {
            case 5:
                ph7 ph7Var = (ph7) this.d;
                jh7 jh7Var = ph7Var.e;
                vh7 vh7Var = ph7Var.g0;
                if (ph7Var.r != null && (i = ph7Var.a) != 1) {
                    View view = co9Var.a;
                    if (view instanceof bf2) {
                        bf2 bf2Var = (bf2) view;
                        if (i == 0) {
                            pg7 c = ph7Var.c(bf2Var.getMessageObject());
                            if (c == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            bf2Var.setDrawSelectionBackground(z);
                            if (c == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            bf2Var.s3(true, z2, false);
                            yg7 yg7Var = vh7Var.d;
                            if (!yg7Var.i && yg7Var.d != null && ph7Var.d(bf2Var)) {
                                ug7 messageObject = bf2Var.getMessageObject();
                                yg7 yg7Var2 = vh7Var.d;
                                ow1 ow1Var = yg7Var2.d;
                                if (ow1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = yg7Var2.e) < 0 || yg7Var2.f <= i2)) {
                                    String str = ow1Var.i;
                                    if (str == null) {
                                        f = null;
                                    } else {
                                        f = h1a.f(messageObject, str, ow1Var.o);
                                    }
                                    yg7 yg7Var3 = vh7Var.d;
                                    if (f != null) {
                                        yg7Var3.e = f[0];
                                        yg7Var3.f = f[1];
                                    } else {
                                        yg7Var3.e = 0;
                                        yg7Var3.f = Math.min(ep7.s1(vh7Var.x).q4.X1.f(), ow1.d(messageObject));
                                    }
                                }
                            }
                            yg7 yg7Var4 = vh7Var.d;
                            if (!yg7Var4.i && yg7Var4.d != null && yg7Var4.e >= 0 && ph7Var.d(bf2Var) && !jh7Var.w()) {
                                yg7 yg7Var5 = vh7Var.d;
                                jh7Var.Z(bf2Var, yg7Var5.e, yg7Var5.f);
                                if (ph7Var.f0) {
                                    ph7Var.P = D(bf2Var, vh7Var.d.e, false);
                                    ph7Var.Q = D(bf2Var, vh7Var.d.f, true);
                                    ph7Var.R = true;
                                    ph7Var.f0 = false;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        bf2Var.setDrawSelectionBackground(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void E(co9 co9Var, int i) {
    }

    private final void F(co9 co9Var, int i) {
    }
}
