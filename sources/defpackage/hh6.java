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
public final class hh6 extends tn9 {
    public final ph6 c;

    public hh6(ph6 ph6Var) {
        this.c = ph6Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        ph6 ph6Var = this.c;
        int i = ph6Var.b2;
        if ((i != 11 && i != 34) || ph6Var.S1) {
            int i2 = vo9Var.f;
            if (i2 == 1 || i2 == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.e2;
    }

    @Override
    public final int d(int i) {
        int i2;
        ph6 ph6Var = this.c;
        if (ph6Var.f2 == i) {
            return 0;
        }
        if (ph6Var.g2 == i) {
            return 2;
        }
        if (ph6Var.h2 == i) {
            return 3;
        }
        if (ph6Var.k2 == i) {
            return 5;
        }
        if (ph6Var.l2 == i) {
            return 6;
        }
        if (ph6Var.T1 == i) {
            return 7;
        }
        if (ph6Var.m2 == i) {
            return 8;
        }
        ArrayList arrayList = ph6Var.o2;
        if (arrayList != null && i >= (i2 = ph6Var.n2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = ph6Var.b2;
        if (i3 != 5 && i3 != 11 && i3 != 34) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        String str;
        boolean z;
        TL_account.requirementToContactPremium requirementtocontactpremium;
        String d0;
        ph6 ph6Var = this.c;
        int i2 = ph6Var.b2;
        HashSet hashSet = ph6Var.s2;
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        boolean z2 = false;
        boolean z3 = true;
        if (i3 != 1) {
            if (i3 != 9) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        ip5 ip5Var = (ip5) view;
                        if (i2 == 5) {
                            TLRPC.Chat chat = (TLRPC.Chat) ph6Var.t2.get(i - ph6Var.i2);
                            String str2 = (String) ph6Var.u2.get(i - ph6Var.i2);
                            String str3 = chat.title;
                            if (i == ph6Var.j2 - 1.0f) {
                                z3 = false;
                            }
                            ip5Var.e(chat, str3, str2, z3);
                            ip5Var.c(hashSet.contains(chat), false);
                            return;
                        } else if (i2 == 11 || i2 == 34) {
                            TLRPC.User user = (TLRPC.User) ph6Var.v2.get(i - ph6Var.i2);
                            ArrayList arrayList = ph6Var.w2;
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
                            ip5Var.V = true;
                            ip5Var.U = requirementtocontactpremium;
                            ip5Var.g();
                            if (z) {
                                d0 = uo6.M0(2131748768, null);
                            } else {
                                d0 = uo6.d0(ph6Var.a, user, null, null);
                            }
                            String m = h03.m(0, user.first_name, user.last_name);
                            if (i == ph6Var.j2 - 1.0f) {
                                z3 = false;
                            }
                            ip5Var.e(user, m, d0, z3);
                            ip5Var.c(hashSet.contains(user), false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                tr5 tr5Var = (tr5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        tr5Var.setText(uo6.M0(2131742137, null));
                        return;
                    } else {
                        tr5Var.setText(uo6.M0(2131748672, null));
                        return;
                    }
                } else if (ph6Var.S1) {
                    tr5Var.setText(uo6.M0(2131752333, null));
                    return;
                } else if (ph6Var.v2.size() == 1) {
                    tr5Var.setText(uo6.M0(2131752330, null));
                    return;
                } else {
                    tr5Var.setText(uo6.M0(2131752329, null));
                    return;
                }
            }
            int i4 = i - ph6Var.n2;
            ArrayList arrayList2 = ph6Var.o2;
            if (arrayList2 != null && i4 >= 0 && i4 < arrayList2.size()) {
                kh6 kh6Var = (kh6) view;
                jh6 jh6Var = (jh6) ph6Var.o2.get(i4);
                hr0 hr0Var = kh6Var.c;
                ImageView imageView = kh6Var.a;
                q4b q4bVar = kh6Var.b;
                if (jh6Var instanceof ih6) {
                    kh6Var.f = (ih6) jh6Var;
                    kh6Var.e = null;
                    imageView.setVisibility(8);
                    q4bVar.setVisibility(8);
                    hr0Var.setVisibility(0);
                    q4b q4bVar2 = kh6Var.d;
                    ih6 ih6Var = kh6Var.f;
                    if (ih6Var.h) {
                        str = "BoostLevelUnlocks";
                    } else {
                        str = "BoostLevel";
                    }
                    q4bVar2.l(uo6.G(ih6Var.g, str, new Object[0]), false);
                    return;
                } else if (jh6Var != null) {
                    kh6Var.f = null;
                    kh6Var.e = jh6Var;
                    imageView.setVisibility(0);
                    imageView.setImageResource(kh6Var.e.a);
                    q4bVar.setVisibility(0);
                    jh6 jh6Var2 = kh6Var.e;
                    if (jh6Var2.d != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(kh6Var.e.d);
                        sb.append("_");
                        int i5 = kh6Var.e.e;
                        uo6.D0();
                        sb.append(uo6.f1(uo6.D0().A.a(i5)));
                        String N0 = uo6.N0(sb.toString());
                        if (N0.startsWith("LOC_ERR")) {
                            N0 = uo6.N0(kh6Var.e.d + "_other");
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                        int indexOf = N0.indexOf("%d");
                        if (indexOf >= 0) {
                            spannableStringBuilder = new SpannableStringBuilder(N0);
                            SpannableString spannableString = new SpannableString(bxb.j(new StringBuilder(), kh6Var.e.e, ""));
                            spannableString.setSpan(new vrc(cn.o()), 0, spannableString.length(), 33);
                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                        }
                        q4bVar.l(spannableStringBuilder, false);
                    } else {
                        String M0 = uo6.M0(jh6Var2.b, null);
                        if (kh6Var.e.c != null) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                            int indexOf2 = M0.indexOf("%s");
                            if (indexOf2 >= 0) {
                                spannableStringBuilder2 = new SpannableStringBuilder(M0);
                                SpannableString spannableString2 = new SpannableString(kh6Var.e.c);
                                spannableString2.setSpan(new vrc(cn.o()), 0, spannableString2.length(), 33);
                                spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                            }
                            q4bVar.l(spannableStringBuilder2, false);
                        } else {
                            q4bVar.l(M0, false);
                        }
                    }
                    hr0Var.setVisibility(8);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) ph6Var.c2.get(i - ph6Var.i2);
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
    public final vo9 x(ViewGroup viewGroup, int i) {
        int i2;
        float f;
        nh6 nh6Var;
        LinearLayout linearLayout;
        int i3;
        Context context = viewGroup.getContext();
        ph6 ph6Var = this.c;
        switch (i) {
            case 1:
                linearLayout = new nb(context, new gh6(this), true, 9);
                nh6Var = linearLayout;
                break;
            case 2:
                int i4 = d7c.U6;
                View quaVar = new qua(context, d7c.u0(i4, ph6Var.K0), 0);
                f8c.h(i4, ph6Var.K0, quaVar);
                nh6Var = quaVar;
                break;
            case 3:
                View tr5Var = new tr5(context);
                tr5Var.setPadding(0, 0, 0, cn.M(8.0f));
                nh6Var = tr5Var;
                break;
            case 4:
                View ip5Var = new ip5(1, 0, ph6Var.K0, context, false, false);
                int i5 = ph6Var.v0;
                ip5Var.setPadding(i5, 0, i5, 0);
                nh6Var = ip5Var;
                break;
            case 5:
                nt4 nt4Var = new nt4(context, null);
                if (ph6Var.b2 == 2) {
                    i2 = 22;
                } else {
                    i2 = 21;
                }
                nt4Var.setViewType(i2);
                nt4Var.setIsSingleCell(true);
                nt4Var.setIgnoreHeightCheck(true);
                nt4Var.setItemsCount(10);
                nh6Var = nt4Var;
                break;
            case 6:
                nh6Var = new la2(ph6Var.getContext(), (byte) 11);
                break;
            case 7:
                FrameLayout frameLayout = new FrameLayout(ph6Var.getContext());
                frameLayout.setPadding(cn.M(6.0f) + ph6Var.v0, 0, cn.M(6.0f) + ph6Var.v0, 0);
                TextView textView = new TextView(context);
                if (ph6Var.K2 == null && fh2.N(ph6Var.a1())) {
                    ph6Var.K2 = new q46(this, (byte) 10);
                }
                int M = cn.M(18.0f);
                int M2 = cn.M(13.0f);
                if (ph6Var.K2 == null) {
                    f = 18.0f;
                } else {
                    f = 50.0f;
                }
                textView.setPadding(M, M2, cn.M(f), cn.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                frameLayout.addView(textView, eff.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M3 = cn.M(8.0f);
                int i6 = d7c.Y6;
                int u0 = d7c.u0(i6, ph6Var.K0);
                int i7 = d7c.c6;
                int p = mr2.p(d7c.u0(i7, ph6Var.K0), 76);
                k3a h0 = d7c.h0(M3, M3, M3, M3, u0, p, p);
                b8c M4 = f8c.M(i6);
                b8c g = f8c.g(i7, 76);
                z6c z6cVar = ph6Var.K0;
                textView.setBackground(h0);
                f8c.j(textView, h0, M4, g, z6cVar);
                f8c.X(textView, d7c.A6, ph6Var.K0);
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final hh6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        hh6 hh6Var = this.b;
                        switch (b) {
                            case 0:
                                ph6 ph6Var2 = hh6Var.c;
                                bq0.z0(ph6Var2.q1, ph6Var2.K0, ph6Var2.U1, null);
                                return;
                            case 1:
                                ph6 ph6Var3 = hh6Var.c;
                                cn.g(ph6Var3.X0());
                                ph6Var3.dismiss();
                                return;
                            case 2:
                                cn.g(hh6Var.c.X0());
                                return;
                            default:
                                ph6 ph6Var4 = hh6Var.c;
                                ph6Var4.K2.run();
                                ph6Var4.dismiss();
                                return;
                        }
                    }
                });
                if (ph6Var.K2 != null) {
                    ImageView imageView = new ImageView(ph6Var.getContext());
                    imageView.setImageResource(2131232393);
                    f8c.s(imageView, d7c.d5, ph6Var.K0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
                    int M5 = cn.M(20.0f);
                    int p2 = mr2.p(d7c.u0(i7, ph6Var.K0), 76);
                    k3a h02 = d7c.h0(M5, M5, M5, M5, 0, p2, p2);
                    b8c g2 = f8c.g(i7, 76);
                    z6c z6cVar2 = ph6Var.K0;
                    imageView.setBackground(h02);
                    f8c.j(imageView, h02, null, g2, z6cVar2);
                    frameLayout.addView(imageView, eff.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    imageView.setOnClickListener(new View.OnClickListener(this) {
                        public final hh6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            hh6 hh6Var = this.b;
                            switch (b) {
                                case 0:
                                    ph6 ph6Var2 = hh6Var.c;
                                    bq0.z0(ph6Var2.q1, ph6Var2.K0, ph6Var2.U1, null);
                                    return;
                                case 1:
                                    ph6 ph6Var3 = hh6Var.c;
                                    cn.g(ph6Var3.X0());
                                    ph6Var3.dismiss();
                                    return;
                                case 2:
                                    cn.g(hh6Var.c.X0());
                                    return;
                                default:
                                    ph6 ph6Var4 = hh6Var.c;
                                    ph6Var4.K2.run();
                                    ph6Var4.dismiss();
                                    return;
                            }
                        }
                    });
                }
                textView.setText(ph6Var.X0());
                textView.setGravity(17);
                nh6Var = frameLayout;
                break;
            case 8:
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setPadding(cn.M(6.0f) + ph6Var.v0, 0, cn.M(6.0f) + ph6Var.v0, 0);
                linearLayout2.setOrientation(1);
                cv6 cv6Var = new cv6(context);
                tj6 tj6Var = new tj6(context, null);
                if (ph6Var.e1()) {
                    i3 = 2131753144;
                } else {
                    i3 = 2131753145;
                }
                SpannableStringBuilder W2 = cn.W2(uo6.M0(i3, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131753143, null));
                spannableStringBuilder.setSpan(new y51(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = ph6Var.getContext().getResources().getDrawable(2131232074).mutate();
                int i8 = d7c.Rc;
                mutate.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
                nr2 nr2Var = new nr2(0, mutate);
                nr2Var.a(i8);
                nr2Var.c(cn.M(18.0f));
                nr2Var.I = cn.M(11.0f);
                nr2Var.r = -cn.M(5.0f);
                spannableString.setSpan(nr2Var, 0, spannableString.length(), 33);
                tj6Var.setText(TextUtils.concat(W2, " ", cn.K2(spannableStringBuilder, spannableString, ">")));
                tj6Var.setTextSize(1, 14.0f);
                tj6Var.setLineSpacing(cn.M(3.0f), 1.0f);
                z6c z6cVar3 = ph6Var.K0;
                if (z6cVar3 instanceof ab3) {
                    f8c.X(tj6Var, d7c.s6, z6cVar3);
                } else {
                    f8c.X(tj6Var, d7c.A6, z6cVar3);
                }
                tj6Var.setGravity(1);
                tj6Var.setOnClickListener(new View.OnClickListener(this) {
                    public final hh6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        hh6 hh6Var = this.b;
                        switch (b) {
                            case 0:
                                ph6 ph6Var2 = hh6Var.c;
                                bq0.z0(ph6Var2.q1, ph6Var2.K0, ph6Var2.U1, null);
                                return;
                            case 1:
                                ph6 ph6Var3 = hh6Var.c;
                                cn.g(ph6Var3.X0());
                                ph6Var3.dismiss();
                                return;
                            case 2:
                                cn.g(hh6Var.c.X0());
                                return;
                            default:
                                ph6 ph6Var4 = hh6Var.c;
                                ph6Var4.K2.run();
                                ph6Var4.dismiss();
                                return;
                        }
                    }
                });
                cv6Var.setOnClickListener(new w75(tj6Var, (byte) 23));
                if (ph6Var.f1()) {
                    d81 d81Var = new d81(ph6Var.K0, context, true);
                    d81Var.i(uo6.M0(2131751690, null), false, true);
                    d81Var.setOnClickListener(new View.OnClickListener(this) {
                        public final hh6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            hh6 hh6Var = this.b;
                            switch (b) {
                                case 0:
                                    ph6 ph6Var2 = hh6Var.c;
                                    bq0.z0(ph6Var2.q1, ph6Var2.K0, ph6Var2.U1, null);
                                    return;
                                case 1:
                                    ph6 ph6Var3 = hh6Var.c;
                                    cn.g(ph6Var3.X0());
                                    ph6Var3.dismiss();
                                    return;
                                case 2:
                                    cn.g(hh6Var.c.X0());
                                    return;
                                default:
                                    ph6 ph6Var4 = hh6Var.c;
                                    ph6Var4.K2.run();
                                    ph6Var4.dismiss();
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.addView(ph6Var.A2, eff.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout3.addView(d81Var, eff.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout2.addView(linearLayout3, eff.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout2.addView(ph6Var.z2, eff.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout2.addView(cv6Var, eff.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout2.addView(tj6Var, eff.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                linearLayout = linearLayout2;
                nh6Var = linearLayout;
                break;
            case 9:
                nh6Var = new kh6(ph6Var, context, ph6Var.K0);
                break;
            default:
                nh6 nh6Var2 = new nh6(ph6Var, context);
                ph6Var.X1 = nh6Var2;
                nh6Var = nh6Var2;
                break;
        }
        return jz6.h(nh6Var, nh6Var, -1, -2);
    }
}
