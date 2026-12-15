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
public final class ta6 extends cg9 {
    public final bb6 c;

    public ta6(bb6 bb6Var) {
        this.c = bb6Var;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        bb6 bb6Var = this.c;
        int i = bb6Var.Y1;
        if ((i != 11 && i != 34) || bb6Var.P1) {
            int i2 = eh9Var.f;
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
        bb6 bb6Var = this.c;
        if (bb6Var.c2 == i) {
            return 0;
        }
        if (bb6Var.d2 == i) {
            return 2;
        }
        if (bb6Var.e2 == i) {
            return 3;
        }
        if (bb6Var.h2 == i) {
            return 5;
        }
        if (bb6Var.i2 == i) {
            return 6;
        }
        if (bb6Var.Q1 == i) {
            return 7;
        }
        if (bb6Var.j2 == i) {
            return 8;
        }
        ArrayList arrayList = bb6Var.l2;
        if (arrayList != null && i >= (i2 = bb6Var.k2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = bb6Var.Y1;
        if (i3 != 5 && i3 != 11 && i3 != 34) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        String str;
        boolean z;
        TL_account.requirementToContactPremium requirementtocontactpremium;
        String d0;
        bb6 bb6Var = this.c;
        int i2 = bb6Var.Y1;
        HashSet hashSet = bb6Var.p2;
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        boolean z2 = false;
        boolean z3 = true;
        if (i3 != 1) {
            if (i3 != 9) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        jj5 jj5Var = (jj5) view;
                        if (i2 == 5) {
                            TLRPC.Chat chat = (TLRPC.Chat) bb6Var.q2.get(i - bb6Var.f2);
                            String str2 = (String) bb6Var.r2.get(i - bb6Var.f2);
                            String str3 = chat.title;
                            if (i == bb6Var.g2 - 1.0f) {
                                z3 = false;
                            }
                            jj5Var.e(chat, str3, str2, z3);
                            jj5Var.c(hashSet.contains(chat), false);
                            return;
                        } else if (i2 == 11 || i2 == 34) {
                            TLRPC.User user = (TLRPC.User) bb6Var.s2.get(i - bb6Var.f2);
                            ArrayList arrayList = bb6Var.t2;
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
                            jj5Var.S = true;
                            jj5Var.R = requirementtocontactpremium;
                            jj5Var.g();
                            if (z) {
                                d0 = hi6.M0(2131748847, null);
                            } else {
                                d0 = hi6.d0(bb6Var.a, user, null, null);
                            }
                            String m = by2.m(0, user.first_name, user.last_name);
                            if (i == bb6Var.g2 - 1.0f) {
                                z3 = false;
                            }
                            jj5Var.e(user, m, d0, z3);
                            jj5Var.c(hashSet.contains(user), false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                vl5 vl5Var = (vl5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        vl5Var.setText(hi6.M0(2131742248, null));
                        return;
                    } else {
                        vl5Var.setText(hi6.M0(2131748751, null));
                        return;
                    }
                } else if (bb6Var.P1) {
                    vl5Var.setText(hi6.M0(2131752368, null));
                    return;
                } else if (bb6Var.s2.size() == 1) {
                    vl5Var.setText(hi6.M0(2131752365, null));
                    return;
                } else {
                    vl5Var.setText(hi6.M0(2131752364, null));
                    return;
                }
            }
            int i4 = i - bb6Var.k2;
            ArrayList arrayList2 = bb6Var.l2;
            if (arrayList2 != null && i4 >= 0 && i4 < arrayList2.size()) {
                wa6 wa6Var = (wa6) view;
                va6 va6Var = (va6) bb6Var.l2.get(i4);
                sp0 sp0Var = wa6Var.c;
                ImageView imageView = wa6Var.a;
                vva vvaVar = wa6Var.b;
                if (va6Var instanceof ua6) {
                    wa6Var.f = (ua6) va6Var;
                    wa6Var.e = null;
                    imageView.setVisibility(8);
                    vvaVar.setVisibility(8);
                    sp0Var.setVisibility(0);
                    vva vvaVar2 = wa6Var.d;
                    ua6 ua6Var = wa6Var.f;
                    if (ua6Var.h) {
                        str = "BoostLevelUnlocks";
                    } else {
                        str = "BoostLevel";
                    }
                    vvaVar2.l(hi6.G(ua6Var.g, str, new Object[0]), false);
                    return;
                } else if (va6Var != null) {
                    wa6Var.f = null;
                    wa6Var.e = va6Var;
                    imageView.setVisibility(0);
                    imageView.setImageResource(wa6Var.e.a);
                    vvaVar.setVisibility(0);
                    va6 va6Var2 = wa6Var.e;
                    if (va6Var2.d != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(wa6Var.e.d);
                        sb.append("_");
                        int i5 = wa6Var.e.e;
                        hi6.D0();
                        sb.append(hi6.f1(hi6.D0().A.a(i5)));
                        String N0 = hi6.N0(sb.toString());
                        if (N0.startsWith("LOC_ERR")) {
                            N0 = hi6.N0(wa6Var.e.d + "_other");
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                        int indexOf = N0.indexOf("%d");
                        if (indexOf >= 0) {
                            spannableStringBuilder = new SpannableStringBuilder(N0);
                            SpannableString spannableString = new SpannableString(ps9.k(new StringBuilder(), wa6Var.e.e, ""));
                            spannableString.setSpan(new dic(bm.o()), 0, spannableString.length(), 33);
                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                        }
                        vvaVar.l(spannableStringBuilder, false);
                    } else {
                        String M0 = hi6.M0(va6Var2.b, null);
                        if (wa6Var.e.c != null) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                            int indexOf2 = M0.indexOf("%s");
                            if (indexOf2 >= 0) {
                                spannableStringBuilder2 = new SpannableStringBuilder(M0);
                                SpannableString spannableString2 = new SpannableString(wa6Var.e.c);
                                spannableString2.setSpan(new dic(bm.o()), 0, spannableString2.length(), 33);
                                spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                            }
                            vvaVar.l(spannableStringBuilder2, false);
                        } else {
                            vvaVar.l(M0, false);
                        }
                    }
                    sp0Var.setVisibility(8);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) bb6Var.Z1.get(i - bb6Var.f2);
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
    public final eh9 x(ViewGroup viewGroup, int i) {
        ViewGroup nbVar;
        int i2;
        za6 za6Var;
        float f;
        int i3;
        Context context = viewGroup.getContext();
        bb6 bb6Var = this.c;
        switch (i) {
            case 1:
                nbVar = new nb(context, new sa6(this), true, 9);
                za6Var = nbVar;
                break;
            case 2:
                int i4 = cyb.U6;
                View zlaVar = new zla(context, cyb.u0(i4, bb6Var.H0), 0);
                ezb.h(i4, bb6Var.H0, zlaVar);
                za6Var = zlaVar;
                break;
            case 3:
                View vl5Var = new vl5(context);
                vl5Var.setPadding(0, 0, 0, bm.M(8.0f));
                za6Var = vl5Var;
                break;
            case 4:
                View jj5Var = new jj5(1, 0, bb6Var.H0, context, false, false);
                int i5 = bb6Var.s0;
                jj5Var.setPadding(i5, 0, i5, 0);
                za6Var = jj5Var;
                break;
            case 5:
                qo4 qo4Var = new qo4(context, null);
                if (bb6Var.Y1 == 2) {
                    i2 = 22;
                } else {
                    i2 = 21;
                }
                qo4Var.setViewType(i2);
                qo4Var.setIsSingleCell(true);
                qo4Var.setIgnoreHeightCheck(true);
                qo4Var.setItemsCount(10);
                za6Var = qo4Var;
                break;
            case 6:
                za6Var = new n82(bb6Var.getContext(), (byte) 11);
                break;
            case 7:
                nbVar = new FrameLayout(bb6Var.getContext());
                nbVar.setPadding(bm.M(6.0f) + bb6Var.s0, 0, bm.M(6.0f) + bb6Var.s0, 0);
                TextView textView = new TextView(context);
                if (bb6Var.H2 == null && bf2.N(bb6Var.Z0())) {
                    bb6Var.H2 = new f86(this, (byte) 2);
                }
                int M = bm.M(18.0f);
                int M2 = bm.M(13.0f);
                if (bb6Var.H2 == null) {
                    f = 18.0f;
                } else {
                    f = 50.0f;
                }
                textView.setPadding(M, M2, bm.M(f), bm.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                nbVar.addView(textView, h3f.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M3 = bm.M(8.0f);
                int i6 = cyb.Y6;
                int u0 = cyb.u0(i6, bb6Var.H0);
                int i7 = cyb.c6;
                int o = hp2.o(cyb.u0(i7, bb6Var.H0), 76);
                wv9 g0 = cyb.g0(M3, M3, M3, M3, u0, o, o);
                azb M4 = ezb.M(i6);
                azb g = ezb.g(i7, 76);
                yxb yxbVar = bb6Var.H0;
                textView.setBackground(g0);
                ezb.j(textView, g0, M4, g, yxbVar);
                ezb.X(textView, cyb.A6, bb6Var.H0);
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final ta6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ta6 ta6Var = this.b;
                        switch (b) {
                            case 0:
                                bb6 bb6Var2 = ta6Var.c;
                                mo0.y0(bb6Var2.n1, bb6Var2.H0, bb6Var2.R1, null);
                                return;
                            case 1:
                                bb6 bb6Var3 = ta6Var.c;
                                bm.g(bb6Var3.W0());
                                bb6Var3.dismiss();
                                return;
                            case 2:
                                bm.g(ta6Var.c.W0());
                                return;
                            default:
                                bb6 bb6Var4 = ta6Var.c;
                                bb6Var4.H2.run();
                                bb6Var4.dismiss();
                                return;
                        }
                    }
                });
                if (bb6Var.H2 != null) {
                    ImageView imageView = new ImageView(bb6Var.getContext());
                    imageView.setImageResource(2131232388);
                    ezb.s(imageView, cyb.d5, bb6Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                    int M5 = bm.M(20.0f);
                    int o2 = hp2.o(cyb.u0(i7, bb6Var.H0), 76);
                    wv9 g02 = cyb.g0(M5, M5, M5, M5, 0, o2, o2);
                    azb g2 = ezb.g(i7, 76);
                    yxb yxbVar2 = bb6Var.H0;
                    imageView.setBackground(g02);
                    ezb.j(imageView, g02, null, g2, yxbVar2);
                    nbVar.addView(imageView, h3f.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    imageView.setOnClickListener(new View.OnClickListener(this) {
                        public final ta6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            ta6 ta6Var = this.b;
                            switch (b) {
                                case 0:
                                    bb6 bb6Var2 = ta6Var.c;
                                    mo0.y0(bb6Var2.n1, bb6Var2.H0, bb6Var2.R1, null);
                                    return;
                                case 1:
                                    bb6 bb6Var3 = ta6Var.c;
                                    bm.g(bb6Var3.W0());
                                    bb6Var3.dismiss();
                                    return;
                                case 2:
                                    bm.g(ta6Var.c.W0());
                                    return;
                                default:
                                    bb6 bb6Var4 = ta6Var.c;
                                    bb6Var4.H2.run();
                                    bb6Var4.dismiss();
                                    return;
                            }
                        }
                    });
                }
                textView.setText(bb6Var.W0());
                textView.setGravity(17);
                za6Var = nbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(bm.M(6.0f) + bb6Var.s0, 0, bm.M(6.0f) + bb6Var.s0, 0);
                linearLayout.setOrientation(1);
                lo6 lo6Var = new lo6(context);
                fd6 fd6Var = new fd6(context, null);
                if (bb6Var.d1()) {
                    i3 = 2131753176;
                } else {
                    i3 = 2131753177;
                }
                SpannableStringBuilder V2 = bm.V2(hi6.M0(i3, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hi6.M0(2131753175, null));
                spannableStringBuilder.setSpan(new j41(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = bb6Var.getContext().getResources().getDrawable(2131232069).mutate();
                int i8 = cyb.Rc;
                mutate.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
                ip2 ip2Var = new ip2(0, mutate);
                ip2Var.a(i8);
                ip2Var.c(bm.M(18.0f));
                ip2Var.F = bm.M(11.0f);
                ip2Var.r = -bm.M(5.0f);
                spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
                fd6Var.setText(TextUtils.concat(V2, " ", bm.J2(spannableStringBuilder, spannableString, ">")));
                fd6Var.setTextSize(1, 14.0f);
                fd6Var.setLineSpacing(bm.M(3.0f), 1.0f);
                yxb yxbVar3 = bb6Var.H0;
                if (yxbVar3 instanceof s83) {
                    ezb.X(fd6Var, cyb.s6, yxbVar3);
                } else {
                    ezb.X(fd6Var, cyb.A6, yxbVar3);
                }
                fd6Var.setGravity(1);
                fd6Var.setOnClickListener(new View.OnClickListener(this) {
                    public final ta6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ta6 ta6Var = this.b;
                        switch (b) {
                            case 0:
                                bb6 bb6Var2 = ta6Var.c;
                                mo0.y0(bb6Var2.n1, bb6Var2.H0, bb6Var2.R1, null);
                                return;
                            case 1:
                                bb6 bb6Var3 = ta6Var.c;
                                bm.g(bb6Var3.W0());
                                bb6Var3.dismiss();
                                return;
                            case 2:
                                bm.g(ta6Var.c.W0());
                                return;
                            default:
                                bb6 bb6Var4 = ta6Var.c;
                                bb6Var4.H2.run();
                                bb6Var4.dismiss();
                                return;
                        }
                    }
                });
                lo6Var.setOnClickListener(new qg5(fd6Var, (byte) 20));
                if (bb6Var.e1()) {
                    o61 o61Var = new o61(bb6Var.H0, context, true);
                    o61Var.i(hi6.M0(2131751726, null), false, true);
                    o61Var.setOnClickListener(new View.OnClickListener(this) {
                        public final ta6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            ta6 ta6Var = this.b;
                            switch (b) {
                                case 0:
                                    bb6 bb6Var2 = ta6Var.c;
                                    mo0.y0(bb6Var2.n1, bb6Var2.H0, bb6Var2.R1, null);
                                    return;
                                case 1:
                                    bb6 bb6Var3 = ta6Var.c;
                                    bm.g(bb6Var3.W0());
                                    bb6Var3.dismiss();
                                    return;
                                case 2:
                                    bm.g(ta6Var.c.W0());
                                    return;
                                default:
                                    bb6 bb6Var4 = ta6Var.c;
                                    bb6Var4.H2.run();
                                    bb6Var4.dismiss();
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(bb6Var.x2, h3f.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(o61Var, h3f.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, h3f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(bb6Var.w2, h3f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(lo6Var, h3f.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(fd6Var, h3f.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                za6Var = linearLayout;
                break;
            case 9:
                za6Var = new wa6(bb6Var, context, bb6Var.H0);
                break;
            default:
                za6 za6Var2 = new za6(bb6Var, context);
                bb6Var.U1 = za6Var2;
                za6Var = za6Var2;
                break;
        }
        return d37.h(za6Var, za6Var, -1, -2);
    }
}
