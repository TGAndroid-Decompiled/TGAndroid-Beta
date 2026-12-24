package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class ib6 extends ai9 {
    public final qb6 c;

    public ib6(qb6 qb6Var) {
        this.c = qb6Var;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        qb6 qb6Var = this.c;
        int i = qb6Var.Y1;
        if ((i != 11 && i != 34) || qb6Var.P1) {
            int i2 = cj9Var.f;
            if (i2 == 1 || i2 == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.b2;
    }

    @Override
    public final int d(int i) {
        int i2;
        qb6 qb6Var = this.c;
        if (qb6Var.c2 == i) {
            return 0;
        }
        if (qb6Var.d2 == i) {
            return 2;
        }
        if (qb6Var.e2 == i) {
            return 3;
        }
        if (qb6Var.h2 == i) {
            return 5;
        }
        if (qb6Var.i2 == i) {
            return 6;
        }
        if (qb6Var.Q1 == i) {
            return 7;
        }
        if (qb6Var.j2 == i) {
            return 8;
        }
        ArrayList arrayList = qb6Var.l2;
        if (arrayList != null && i >= (i2 = qb6Var.k2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = qb6Var.Y1;
        if (i3 != 5 && i3 != 11 && i3 != 34) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        String str;
        boolean z;
        TL_account.requirementToContactPremium requirementtocontactpremium;
        String d0;
        qb6 qb6Var = this.c;
        int i2 = qb6Var.Y1;
        HashSet hashSet = qb6Var.p2;
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        boolean z2 = false;
        boolean z3 = true;
        if (i3 != 1) {
            if (i3 != 9) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        xj5 xj5Var = (xj5) view;
                        if (i2 == 5) {
                            TLRPC.Chat chat = (TLRPC.Chat) qb6Var.q2.get(i - qb6Var.f2);
                            String str2 = (String) qb6Var.r2.get(i - qb6Var.f2);
                            String str3 = chat.title;
                            if (i == qb6Var.g2 - 1.0f) {
                                z3 = false;
                            }
                            xj5Var.e(chat, str3, str2, z3);
                            xj5Var.c(hashSet.contains(chat), false);
                            return;
                        } else if (i2 == 11 || i2 == 34) {
                            TLRPC.User user = (TLRPC.User) qb6Var.s2.get(i - qb6Var.f2);
                            ArrayList arrayList = qb6Var.t2;
                            if (arrayList != null && arrayList.contains(Long.valueOf(user.id))) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                requirementtocontactpremium = new TL_account.requirementToContactPremium();
                            } else {
                                requirementtocontactpremium = null;
                            }
                            xj5Var.S = true;
                            xj5Var.R = requirementtocontactpremium;
                            xj5Var.g();
                            if (z) {
                                d0 = wi6.M0(2131748798, null);
                            } else {
                                d0 = wi6.d0(qb6Var.a, user, null, null);
                            }
                            String m = yx2.m(0, user.first_name, user.last_name);
                            if (i == qb6Var.g2 - 1.0f) {
                                z3 = false;
                            }
                            xj5Var.e(user, m, d0, z3);
                            xj5Var.c(hashSet.contains(user), false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                jm5 jm5Var = (jm5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        jm5Var.setText(wi6.M0(2131742165, null));
                        return;
                    } else {
                        jm5Var.setText(wi6.M0(2131748702, null));
                        return;
                    }
                } else if (qb6Var.P1) {
                    jm5Var.setText(wi6.M0(2131752365, null));
                    return;
                } else if (qb6Var.s2.size() == 1) {
                    jm5Var.setText(wi6.M0(2131752362, null));
                    return;
                } else {
                    jm5Var.setText(wi6.M0(2131752361, null));
                    return;
                }
            }
            int i4 = i - qb6Var.k2;
            ArrayList arrayList2 = qb6Var.l2;
            if (arrayList2 != null && i4 >= 0 && i4 < arrayList2.size()) {
                lb6 lb6Var = (lb6) view;
                kb6 kb6Var = (kb6) qb6Var.l2.get(i4);
                qp0 qp0Var = lb6Var.c;
                ImageView imageView = lb6Var.a;
                xxa xxaVar = lb6Var.b;
                if (kb6Var instanceof jb6) {
                    lb6Var.f = (jb6) kb6Var;
                    lb6Var.e = null;
                    imageView.setVisibility(8);
                    xxaVar.setVisibility(8);
                    qp0Var.setVisibility(0);
                    xxa xxaVar2 = lb6Var.d;
                    jb6 jb6Var = lb6Var.f;
                    if (jb6Var.h) {
                        str = "BoostLevelUnlocks";
                    } else {
                        str = "BoostLevel";
                    }
                    xxaVar2.l(wi6.G(jb6Var.g, str, new Object[0]), false);
                    return;
                } else if (kb6Var != null) {
                    lb6Var.f = null;
                    lb6Var.e = kb6Var;
                    imageView.setVisibility(0);
                    imageView.setImageResource(lb6Var.e.a);
                    xxaVar.setVisibility(0);
                    kb6 kb6Var2 = lb6Var.e;
                    if (kb6Var2.d != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(lb6Var.e.d);
                        sb.append("_");
                        int i5 = lb6Var.e.e;
                        wi6.D0();
                        sb.append(wi6.f1(wi6.D0().A.a(i5)));
                        String N0 = wi6.N0(sb.toString());
                        if (N0.startsWith("LOC_ERR")) {
                            N0 = wi6.N0(lb6Var.e.d + "_other");
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                        int indexOf = N0.indexOf("%d");
                        if (indexOf >= 0) {
                            spannableStringBuilder = new SpannableStringBuilder(N0);
                            SpannableString spannableString = new SpannableString(nu9.l(new StringBuilder(), lb6Var.e.e, ""));
                            spannableString.setSpan(new vkc(bm.o()), 0, spannableString.length(), 33);
                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                        }
                        xxaVar.l(spannableStringBuilder, false);
                    } else {
                        String M0 = wi6.M0(kb6Var2.b, null);
                        if (lb6Var.e.c != null) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                            int indexOf2 = M0.indexOf("%s");
                            if (indexOf2 >= 0) {
                                spannableStringBuilder2 = new SpannableStringBuilder(M0);
                                SpannableString spannableString2 = new SpannableString(lb6Var.e.c);
                                spannableString2.setSpan(new vkc(bm.o()), 0, spannableString2.length(), 33);
                                spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                            }
                            xxaVar.l(spannableStringBuilder2, false);
                        } else {
                            xxaVar.l(M0, false);
                        }
                    }
                    qp0Var.setVisibility(8);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) qb6Var.Z1.get(i - qb6Var.f2);
        nb nbVar = (nb) view;
        TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
        nbVar.a(chat2, false);
        boolean contains = hashSet.contains(chat2);
        if (currentChannel == chat2) {
            z2 = true;
        }
        nbVar.r.a(contains, z2);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        ViewGroup nbVar;
        int i2;
        ob6 ob6Var;
        float f;
        int i3;
        Context context = viewGroup.getContext();
        qb6 qb6Var = this.c;
        switch (i) {
            case 1:
                nbVar = new nb(context, new hb6(this), true, 9);
                ob6Var = nbVar;
                break;
            case 2:
                int i4 = p0c.U6;
                View aoaVar = new aoa(context, p0c.u0(i4, qb6Var.H0), 0);
                r1c.h(i4, qb6Var.H0, aoaVar);
                ob6Var = aoaVar;
                break;
            case 3:
                View jm5Var = new jm5(context);
                jm5Var.setPadding(0, 0, 0, bm.M(8.0f));
                ob6Var = jm5Var;
                break;
            case 4:
                View xj5Var = new xj5(1, 0, qb6Var.H0, context, false, false);
                int i5 = qb6Var.s0;
                xj5Var.setPadding(i5, 0, i5, 0);
                ob6Var = xj5Var;
                break;
            case 5:
                po4 po4Var = new po4(context, null);
                if (qb6Var.Y1 == 2) {
                    i2 = 22;
                } else {
                    i2 = 21;
                }
                po4Var.setViewType(i2);
                po4Var.setIsSingleCell(true);
                po4Var.setIgnoreHeightCheck(true);
                po4Var.setItemsCount(10);
                ob6Var = po4Var;
                break;
            case 6:
                ob6Var = new i82(qb6Var.getContext(), (byte) 11);
                break;
            case 7:
                nbVar = new FrameLayout(qb6Var.getContext());
                nbVar.setPadding(bm.M(6.0f) + qb6Var.s0, 0, bm.M(6.0f) + qb6Var.s0, 0);
                TextView textView = new TextView(context);
                if (qb6Var.H2 == null && bf2.N(qb6Var.a1())) {
                    qb6Var.H2 = new v86(this, (byte) 2);
                }
                int M = bm.M(18.0f);
                int M2 = bm.M(13.0f);
                if (qb6Var.H2 == null) {
                    f = 18.0f;
                } else {
                    f = 50.0f;
                }
                textView.setPadding(M, M2, bm.M(f), bm.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                nbVar.addView(textView, n6f.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M3 = bm.M(8.0f);
                int i6 = p0c.Y6;
                int u0 = p0c.u0(i6, qb6Var.H0);
                int i7 = p0c.c6;
                int p = fp2.p(p0c.u0(i7, qb6Var.H0), 76);
                tx9 h0 = p0c.h0(M3, M3, M3, M3, u0, p, p);
                n1c M4 = r1c.M(i6);
                n1c g = r1c.g(i7, 76);
                k0c k0cVar = qb6Var.H0;
                textView.setBackground(h0);
                r1c.j(textView, h0, M4, g, k0cVar);
                r1c.X(textView, p0c.A6, qb6Var.H0);
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final ib6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ib6 ib6Var = this.b;
                        switch (b) {
                            case 0:
                                qb6 qb6Var2 = ib6Var.c;
                                ko0.z0(qb6Var2.n1, qb6Var2.H0, qb6Var2.R1, null);
                                return;
                            case 1:
                                qb6 qb6Var3 = ib6Var.c;
                                bm.g(qb6Var3.X0());
                                qb6Var3.dismiss();
                                return;
                            case 2:
                                bm.g(ib6Var.c.X0());
                                return;
                            default:
                                qb6 qb6Var4 = ib6Var.c;
                                qb6Var4.H2.run();
                                qb6Var4.dismiss();
                                return;
                        }
                    }
                });
                if (qb6Var.H2 != null) {
                    ImageView imageView = new ImageView(qb6Var.getContext());
                    imageView.setImageResource(2131232392);
                    r1c.s(imageView, p0c.d5, qb6Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                    int M5 = bm.M(20.0f);
                    int p2 = fp2.p(p0c.u0(i7, qb6Var.H0), 76);
                    tx9 h02 = p0c.h0(M5, M5, M5, M5, 0, p2, p2);
                    n1c g2 = r1c.g(i7, 76);
                    k0c k0cVar2 = qb6Var.H0;
                    imageView.setBackground(h02);
                    r1c.j(imageView, h02, null, g2, k0cVar2);
                    nbVar.addView(imageView, n6f.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    imageView.setOnClickListener(new View.OnClickListener(this) {
                        public final ib6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            ib6 ib6Var = this.b;
                            switch (b) {
                                case 0:
                                    qb6 qb6Var2 = ib6Var.c;
                                    ko0.z0(qb6Var2.n1, qb6Var2.H0, qb6Var2.R1, null);
                                    return;
                                case 1:
                                    qb6 qb6Var3 = ib6Var.c;
                                    bm.g(qb6Var3.X0());
                                    qb6Var3.dismiss();
                                    return;
                                case 2:
                                    bm.g(ib6Var.c.X0());
                                    return;
                                default:
                                    qb6 qb6Var4 = ib6Var.c;
                                    qb6Var4.H2.run();
                                    qb6Var4.dismiss();
                                    return;
                            }
                        }
                    });
                }
                textView.setText(qb6Var.X0());
                textView.setGravity(17);
                ob6Var = nbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(bm.M(6.0f) + qb6Var.s0, 0, bm.M(6.0f) + qb6Var.s0, 0);
                linearLayout.setOrientation(1);
                dp6 dp6Var = new dp6(context);
                ud6 ud6Var = new ud6(context, null);
                if (qb6Var.e1()) {
                    i3 = 2131753176;
                } else {
                    i3 = 2131753177;
                }
                SpannableStringBuilder W2 = bm.W2(wi6.M0(i3, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131753175, null));
                spannableStringBuilder.setSpan(new g41(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = qb6Var.getContext().getResources().getDrawable(2131232073).mutate();
                int i8 = p0c.Rc;
                mutate.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
                gp2 gp2Var = new gp2(0, mutate);
                gp2Var.a(i8);
                gp2Var.c(bm.M(18.0f));
                gp2Var.F = bm.M(11.0f);
                gp2Var.r = -bm.M(5.0f);
                spannableString.setSpan(gp2Var, 0, spannableString.length(), 33);
                ud6Var.setText(TextUtils.concat(W2, " ", bm.K2(spannableStringBuilder, spannableString, ">")));
                ud6Var.setTextSize(1, 14.0f);
                ud6Var.setLineSpacing(bm.M(3.0f), 1.0f);
                k0c k0cVar3 = qb6Var.H0;
                if (k0cVar3 instanceof n83) {
                    r1c.X(ud6Var, p0c.s6, k0cVar3);
                } else {
                    r1c.X(ud6Var, p0c.A6, k0cVar3);
                }
                ud6Var.setGravity(1);
                ud6Var.setOnClickListener(new View.OnClickListener(this) {
                    public final ib6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ib6 ib6Var = this.b;
                        switch (b) {
                            case 0:
                                qb6 qb6Var2 = ib6Var.c;
                                ko0.z0(qb6Var2.n1, qb6Var2.H0, qb6Var2.R1, null);
                                return;
                            case 1:
                                qb6 qb6Var3 = ib6Var.c;
                                bm.g(qb6Var3.X0());
                                qb6Var3.dismiss();
                                return;
                            case 2:
                                bm.g(ib6Var.c.X0());
                                return;
                            default:
                                qb6 qb6Var4 = ib6Var.c;
                                qb6Var4.H2.run();
                                qb6Var4.dismiss();
                                return;
                        }
                    }
                });
                dp6Var.setOnClickListener(new uf5(ud6Var, (byte) 21));
                if (qb6Var.f1()) {
                    l61 l61Var = new l61(qb6Var.H0, context, true);
                    l61Var.i(wi6.M0(2131751723, null), false, true);
                    l61Var.setOnClickListener(new View.OnClickListener(this) {
                        public final ib6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            ib6 ib6Var = this.b;
                            switch (b) {
                                case 0:
                                    qb6 qb6Var2 = ib6Var.c;
                                    ko0.z0(qb6Var2.n1, qb6Var2.H0, qb6Var2.R1, null);
                                    return;
                                case 1:
                                    qb6 qb6Var3 = ib6Var.c;
                                    bm.g(qb6Var3.X0());
                                    qb6Var3.dismiss();
                                    return;
                                case 2:
                                    bm.g(ib6Var.c.X0());
                                    return;
                                default:
                                    qb6 qb6Var4 = ib6Var.c;
                                    qb6Var4.H2.run();
                                    qb6Var4.dismiss();
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(qb6Var.x2, n6f.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(l61Var, n6f.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, n6f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(qb6Var.w2, n6f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(dp6Var, n6f.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(ud6Var, n6f.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                ob6Var = linearLayout;
                break;
            case 9:
                ob6Var = new lb6(qb6Var, context, qb6Var.H0);
                break;
            default:
                ob6 ob6Var2 = new ob6(qb6Var, context);
                qb6Var.U1 = ob6Var2;
                ob6Var = ob6Var2;
                break;
        }
        return j47.h(ob6Var, ob6Var, -1, -2);
    }
}
