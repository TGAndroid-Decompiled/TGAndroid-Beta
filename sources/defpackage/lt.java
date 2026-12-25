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
public final class lt extends zn9 {
    public final byte c;
    public final Object d;

    public lt(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(dg2 dg2Var, int i, boolean z) {
        int i2;
        ArrayList arrayList;
        CharSequence charSequence;
        int lineTop;
        float r;
        oh7 oh7Var;
        int lineTop2;
        if (dg2Var != null) {
            kg2 kg2Var = dg2Var.Hb;
            qh7 messageObject = dg2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.z2 != null) {
                    dg2Var.g3(true);
                    s1a s1aVar = messageObject.z2;
                    ArrayList arrayList2 = s1aVar.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) s1aVar.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((p5c) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((p5c) arrayList2.get(size)).getY() + dg2Var.x0;
                                if (z) {
                                    lineTop2 = a.getLineBottom(lineForOffset);
                                } else {
                                    lineTop2 = a.getLineTop(lineForOffset);
                                }
                                return y + lineTop2;
                            }
                        }
                    }
                } else if (messageObject.g1() == 0) {
                    if (!TextUtils.isEmpty(messageObject.z) && (oh7Var = dg2Var.s3) != null) {
                        i2 = (int) dg2Var.z3;
                        charSequence = messageObject.z;
                        arrayList = oh7Var.f;
                    } else {
                        dg2Var.g3(true);
                        int i3 = dg2Var.x0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.C2;
                        if (dg2Var.y1) {
                            i2 = hd9.v(10.0f, dg2Var.Z1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            nh7 nh7Var = (nh7) arrayList.get(i4);
                            StaticLayout staticLayout = nh7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = nh7Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    r = i2 + ((int) (nh7Var.r(arrayList, kg2Var) + nh7Var.f + nh7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - nh7Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    r = lineTop + nh7Var.r(arrayList, kg2Var) + i2 + nh7Var.f;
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
                return ((qt) obj).i3.size();
            case 1:
                return ((ee0) obj).i3.size() + 1;
            case 2:
                return ((mb1) obj).O;
            case 3:
            case 4:
                return 1;
            case 5:
                sh7 sh7Var = ((mi7) obj).r;
                if (sh7Var == null) {
                    return 0;
                }
                return sh7Var.f.size();
            default:
                return ((bk8) obj).f.size();
        }
    }

    @Override
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                ArrayList arrayList = ((ee0) obj).i3;
                if (i >= arrayList.size()) {
                    return 1L;
                }
                return ((de0) arrayList.get(i)).a;
            case 2:
                mb1 mb1Var = (mb1) obj;
                return ((mb1Var.M - (i / 12)) * 100) + (mb1Var.N - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 1:
                if (i < ((ee0) this.d).i3.size()) {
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
    public final void t(defpackage.vo9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lt.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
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
                ot otVar = new ot(context);
                linearLayout.c = otVar;
                otVar.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
                linearLayout.addView(otVar, eff.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(d7c.v0(null, d7c.A6, false));
                linearLayout.addView(textView, eff.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, cn.M(0.5f)));
                paint2.setColor(-1);
                return new vo9(linearLayout);
            case 1:
                ee0 ee0Var = (ee0) obj;
                return new vo9(new fe0(ee0Var.n3, ee0Var.getContext()));
            case 2:
                return new vo9(new jb1((mb1) obj, viewGroup.getContext()));
            case 3:
                return new vo9(((t92) obj).P);
            case 4:
                return new vo9(new wb((byte) 7, ((pb2) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                mi7 mi7Var = (mi7) obj;
                si7 si7Var = mi7Var.g0;
                ki7 ki7Var = new ki7(this, context2, si7Var.x, mi7Var.N, si7Var.J);
                ki7Var.setClipChildren(false);
                ki7Var.setClipToPadding(false);
                ki7Var.setDelegate(new li7(this));
                return new vo9(ki7Var);
            default:
                tj6 tj6Var = new tj6(viewGroup.getContext(), null);
                tj6Var.setGravity(17);
                tj6Var.setTypeface(cn.o());
                tj6Var.setTextSize(1, 14.0f);
                tj6Var.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
                tj6Var.setEllipsize(TextUtils.TruncateAt.END);
                tj6Var.setSingleLine();
                tj6Var.setMaxLines(1);
                tj6Var.setLayoutParams(new ho9(-2, cn.M(28.0f)));
                slf.b(tj6Var, 0.075f, 1.4f);
                return new vo9(tj6Var);
        }
    }

    @Override
    public final void y(vo9 vo9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] f;
        switch (this.c) {
            case 5:
                mi7 mi7Var = (mi7) this.d;
                gi7 gi7Var = mi7Var.e;
                si7 si7Var = mi7Var.g0;
                if (mi7Var.r != null && (i = mi7Var.a) != 1) {
                    View view = vo9Var.a;
                    if (view instanceof dg2) {
                        dg2 dg2Var = (dg2) view;
                        if (i == 0) {
                            lh7 c = mi7Var.c(dg2Var.getMessageObject());
                            if (c == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            dg2Var.setDrawSelectionBackground(z);
                            if (c == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            dg2Var.A3(true, z2, false);
                            uh7 uh7Var = si7Var.d;
                            if (!uh7Var.i && uh7Var.d != null && mi7Var.d(dg2Var)) {
                                qh7 messageObject = dg2Var.getMessageObject();
                                uh7 uh7Var2 = si7Var.d;
                                lx1 lx1Var = uh7Var2.d;
                                if (lx1Var.m && messageObject != null && messageObject.z2 != null && ((i2 = uh7Var2.e) < 0 || uh7Var2.f <= i2)) {
                                    String str = lx1Var.i;
                                    if (str == null) {
                                        f = null;
                                    } else {
                                        f = w1a.f(messageObject, str, lx1Var.o);
                                    }
                                    uh7 uh7Var3 = si7Var.d;
                                    if (f != null) {
                                        uh7Var3.e = f[0];
                                        uh7Var3.f = f[1];
                                    } else {
                                        uh7Var3.e = 0;
                                        uh7Var3.f = Math.min(cq7.w1(si7Var.x).r4.c2.f(), lx1.d(messageObject));
                                    }
                                }
                            }
                            uh7 uh7Var4 = si7Var.d;
                            if (!uh7Var4.i && uh7Var4.d != null && uh7Var4.e >= 0 && mi7Var.d(dg2Var) && !gi7Var.w()) {
                                uh7 uh7Var5 = si7Var.d;
                                gi7Var.Z(dg2Var, uh7Var5.e, uh7Var5.f);
                                if (mi7Var.f0) {
                                    mi7Var.P = D(dg2Var, si7Var.d.e, false);
                                    mi7Var.Q = D(dg2Var, si7Var.d.f, true);
                                    mi7Var.R = true;
                                    mi7Var.f0 = false;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        dg2Var.setDrawSelectionBackground(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void E(vo9 vo9Var, int i) {
    }

    private final void F(vo9 vo9Var, int i) {
    }
}
