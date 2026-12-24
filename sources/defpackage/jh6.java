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
public final class jh6 extends to9 {
    public final rh6 c;

    public jh6(rh6 rh6Var) {
        this.c = rh6Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        rh6 rh6Var = this.c;
        int i = rh6Var.b2;
        if ((i != 11 && i != 34) || rh6Var.S1) {
            int i2 = vp9Var.f;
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
        rh6 rh6Var = this.c;
        if (rh6Var.f2 == i) {
            return 0;
        }
        if (rh6Var.g2 == i) {
            return 2;
        }
        if (rh6Var.h2 == i) {
            return 3;
        }
        if (rh6Var.k2 == i) {
            return 5;
        }
        if (rh6Var.l2 == i) {
            return 6;
        }
        if (rh6Var.T1 == i) {
            return 7;
        }
        if (rh6Var.m2 == i) {
            return 8;
        }
        ArrayList arrayList = rh6Var.o2;
        if (arrayList != null && i >= (i2 = rh6Var.n2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = rh6Var.b2;
        if (i3 != 5 && i3 != 11 && i3 != 34) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        String str;
        boolean z;
        TL_account.requirementToContactPremium requirementtocontactpremium;
        String d0;
        rh6 rh6Var = this.c;
        int i2 = rh6Var.b2;
        HashSet hashSet = rh6Var.s2;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        boolean z2 = false;
        boolean z3 = true;
        if (i3 != 1) {
            if (i3 != 9) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        mp5 mp5Var = (mp5) view;
                        if (i2 == 5) {
                            TLRPC.Chat chat = (TLRPC.Chat) rh6Var.t2.get(i - rh6Var.i2);
                            String str2 = (String) rh6Var.u2.get(i - rh6Var.i2);
                            String str3 = chat.title;
                            if (i == rh6Var.j2 - 1.0f) {
                                z3 = false;
                            }
                            mp5Var.e(chat, str3, str2, z3);
                            mp5Var.c(hashSet.contains(chat), false);
                            return;
                        } else if (i2 == 11 || i2 == 34) {
                            TLRPC.User user = (TLRPC.User) rh6Var.v2.get(i - rh6Var.i2);
                            ArrayList arrayList = rh6Var.w2;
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
                            mp5Var.V = true;
                            mp5Var.U = requirementtocontactpremium;
                            mp5Var.g();
                            if (z) {
                                d0 = xo6.M0(2131748765, null);
                            } else {
                                d0 = xo6.d0(rh6Var.a, user, null, null);
                            }
                            String m = j03.m(0, user.first_name, user.last_name);
                            if (i == rh6Var.j2 - 1.0f) {
                                z3 = false;
                            }
                            mp5Var.e(user, m, d0, z3);
                            mp5Var.c(hashSet.contains(user), false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                xr5 xr5Var = (xr5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        xr5Var.setText(xo6.M0(2131742134, null));
                        return;
                    } else {
                        xr5Var.setText(xo6.M0(2131748669, null));
                        return;
                    }
                } else if (rh6Var.S1) {
                    xr5Var.setText(xo6.M0(2131752333, null));
                    return;
                } else if (rh6Var.v2.size() == 1) {
                    xr5Var.setText(xo6.M0(2131752330, null));
                    return;
                } else {
                    xr5Var.setText(xo6.M0(2131752329, null));
                    return;
                }
            }
            int i4 = i - rh6Var.n2;
            ArrayList arrayList2 = rh6Var.o2;
            if (arrayList2 != null && i4 >= 0 && i4 < arrayList2.size()) {
                mh6 mh6Var = (mh6) view;
                lh6 lh6Var = (lh6) rh6Var.o2.get(i4);
                ir0 ir0Var = mh6Var.c;
                ImageView imageView = mh6Var.a;
                p5b p5bVar = mh6Var.b;
                if (lh6Var instanceof kh6) {
                    mh6Var.f = (kh6) lh6Var;
                    mh6Var.e = null;
                    imageView.setVisibility(8);
                    p5bVar.setVisibility(8);
                    ir0Var.setVisibility(0);
                    p5b p5bVar2 = mh6Var.d;
                    kh6 kh6Var = mh6Var.f;
                    if (kh6Var.h) {
                        str = "BoostLevelUnlocks";
                    } else {
                        str = "BoostLevel";
                    }
                    p5bVar2.l(xo6.G(kh6Var.g, str, new Object[0]), false);
                    return;
                } else if (lh6Var != null) {
                    mh6Var.f = null;
                    mh6Var.e = lh6Var;
                    imageView.setVisibility(0);
                    imageView.setImageResource(mh6Var.e.a);
                    p5bVar.setVisibility(0);
                    lh6 lh6Var2 = mh6Var.e;
                    if (lh6Var2.d != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(mh6Var.e.d);
                        sb.append("_");
                        int i5 = mh6Var.e.e;
                        xo6.D0();
                        sb.append(xo6.f1(xo6.D0().A.a(i5)));
                        String N0 = xo6.N0(sb.toString());
                        if (N0.startsWith("LOC_ERR")) {
                            N0 = xo6.N0(mh6Var.e.d + "_other");
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                        int indexOf = N0.indexOf("%d");
                        if (indexOf >= 0) {
                            spannableStringBuilder = new SpannableStringBuilder(N0);
                            SpannableString spannableString = new SpannableString(xyb.i(new StringBuilder(), mh6Var.e.e, ""));
                            spannableString.setSpan(new etc(cn.o()), 0, spannableString.length(), 33);
                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                        }
                        p5bVar.l(spannableStringBuilder, false);
                    } else {
                        String M0 = xo6.M0(lh6Var2.b, null);
                        if (mh6Var.e.c != null) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                            int indexOf2 = M0.indexOf("%s");
                            if (indexOf2 >= 0) {
                                spannableStringBuilder2 = new SpannableStringBuilder(M0);
                                SpannableString spannableString2 = new SpannableString(mh6Var.e.c);
                                spannableString2.setSpan(new etc(cn.o()), 0, spannableString2.length(), 33);
                                spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                            }
                            p5bVar.l(spannableStringBuilder2, false);
                        } else {
                            p5bVar.l(M0, false);
                        }
                    }
                    ir0Var.setVisibility(8);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) rh6Var.c2.get(i - rh6Var.i2);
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
    public final vp9 x(ViewGroup viewGroup, int i) {
        ViewGroup nbVar;
        int i2;
        ph6 ph6Var;
        float f;
        int i3;
        Context context = viewGroup.getContext();
        rh6 rh6Var = this.c;
        switch (i) {
            case 1:
                nbVar = new nb(context, new ih6(this), true, 9);
                ph6Var = nbVar;
                break;
            case 2:
                int i4 = l8c.U6;
                View qvaVar = new qva(context, l8c.u0(i4, rh6Var.K0), 0);
                n9c.h(i4, rh6Var.K0, qvaVar);
                ph6Var = qvaVar;
                break;
            case 3:
                View xr5Var = new xr5(context);
                xr5Var.setPadding(0, 0, 0, cn.M(8.0f));
                ph6Var = xr5Var;
                break;
            case 4:
                View mp5Var = new mp5(1, 0, rh6Var.K0, context, false, false);
                int i5 = rh6Var.v0;
                mp5Var.setPadding(i5, 0, i5, 0);
                ph6Var = mp5Var;
                break;
            case 5:
                pt4 pt4Var = new pt4(context, null);
                if (rh6Var.b2 == 2) {
                    i2 = 22;
                } else {
                    i2 = 21;
                }
                pt4Var.setViewType(i2);
                pt4Var.setIsSingleCell(true);
                pt4Var.setIgnoreHeightCheck(true);
                pt4Var.setItemsCount(10);
                ph6Var = pt4Var;
                break;
            case 6:
                ph6Var = new na2(rh6Var.getContext(), (byte) 11);
                break;
            case 7:
                nbVar = new FrameLayout(rh6Var.getContext());
                nbVar.setPadding(cn.M(6.0f) + rh6Var.v0, 0, cn.M(6.0f) + rh6Var.v0, 0);
                TextView textView = new TextView(context);
                if (rh6Var.K2 == null && hh2.N(rh6Var.a1())) {
                    rh6Var.K2 = new u46(this, (byte) 8);
                }
                int M = cn.M(18.0f);
                int M2 = cn.M(13.0f);
                if (rh6Var.K2 == null) {
                    f = 18.0f;
                } else {
                    f = 50.0f;
                }
                textView.setPadding(M, M2, cn.M(f), cn.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                nbVar.addView(textView, mgf.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M3 = cn.M(8.0f);
                int i6 = l8c.Y6;
                int u0 = l8c.u0(i6, rh6Var.K0);
                int i7 = l8c.c6;
                int p = or2.p(l8c.u0(i7, rh6Var.K0), 76);
                l4a h0 = l8c.h0(M3, M3, M3, M3, u0, p, p);
                j9c M4 = n9c.M(i6);
                j9c g = n9c.g(i7, 76);
                h8c h8cVar = rh6Var.K0;
                textView.setBackground(h0);
                n9c.j(textView, h0, M4, g, h8cVar);
                n9c.X(textView, l8c.A6, rh6Var.K0);
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final jh6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        jh6 jh6Var = this.b;
                        switch (b) {
                            case 0:
                                rh6 rh6Var2 = jh6Var.c;
                                cq0.z0(rh6Var2.q1, rh6Var2.K0, rh6Var2.U1, null);
                                return;
                            case 1:
                                rh6 rh6Var3 = jh6Var.c;
                                cn.g(rh6Var3.X0());
                                rh6Var3.dismiss();
                                return;
                            case 2:
                                cn.g(jh6Var.c.X0());
                                return;
                            default:
                                rh6 rh6Var4 = jh6Var.c;
                                rh6Var4.K2.run();
                                rh6Var4.dismiss();
                                return;
                        }
                    }
                });
                if (rh6Var.K2 != null) {
                    ImageView imageView = new ImageView(rh6Var.getContext());
                    imageView.setImageResource(2131232393);
                    n9c.s(imageView, l8c.d5, rh6Var.K0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
                    int M5 = cn.M(20.0f);
                    int p2 = or2.p(l8c.u0(i7, rh6Var.K0), 76);
                    l4a h02 = l8c.h0(M5, M5, M5, M5, 0, p2, p2);
                    j9c g2 = n9c.g(i7, 76);
                    h8c h8cVar2 = rh6Var.K0;
                    imageView.setBackground(h02);
                    n9c.j(imageView, h02, null, g2, h8cVar2);
                    nbVar.addView(imageView, mgf.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    imageView.setOnClickListener(new View.OnClickListener(this) {
                        public final jh6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            jh6 jh6Var = this.b;
                            switch (b) {
                                case 0:
                                    rh6 rh6Var2 = jh6Var.c;
                                    cq0.z0(rh6Var2.q1, rh6Var2.K0, rh6Var2.U1, null);
                                    return;
                                case 1:
                                    rh6 rh6Var3 = jh6Var.c;
                                    cn.g(rh6Var3.X0());
                                    rh6Var3.dismiss();
                                    return;
                                case 2:
                                    cn.g(jh6Var.c.X0());
                                    return;
                                default:
                                    rh6 rh6Var4 = jh6Var.c;
                                    rh6Var4.K2.run();
                                    rh6Var4.dismiss();
                                    return;
                            }
                        }
                    });
                }
                textView.setText(rh6Var.X0());
                textView.setGravity(17);
                ph6Var = nbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(cn.M(6.0f) + rh6Var.v0, 0, cn.M(6.0f) + rh6Var.v0, 0);
                linearLayout.setOrientation(1);
                fv6 fv6Var = new fv6(context);
                vj6 vj6Var = new vj6(context, null);
                if (rh6Var.e1()) {
                    i3 = 2131753144;
                } else {
                    i3 = 2131753145;
                }
                SpannableStringBuilder W2 = cn.W2(xo6.M0(i3, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131753143, null));
                spannableStringBuilder.setSpan(new a61(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = rh6Var.getContext().getResources().getDrawable(2131232074).mutate();
                int i8 = l8c.Rc;
                mutate.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
                pr2 pr2Var = new pr2(0, mutate);
                pr2Var.a(i8);
                pr2Var.c(cn.M(18.0f));
                pr2Var.I = cn.M(11.0f);
                pr2Var.r = -cn.M(5.0f);
                spannableString.setSpan(pr2Var, 0, spannableString.length(), 33);
                vj6Var.setText(TextUtils.concat(W2, " ", cn.K2(spannableStringBuilder, spannableString, ">")));
                vj6Var.setTextSize(1, 14.0f);
                vj6Var.setLineSpacing(cn.M(3.0f), 1.0f);
                h8c h8cVar3 = rh6Var.K0;
                if (h8cVar3 instanceof cb3) {
                    n9c.X(vj6Var, l8c.s6, h8cVar3);
                } else {
                    n9c.X(vj6Var, l8c.A6, h8cVar3);
                }
                vj6Var.setGravity(1);
                vj6Var.setOnClickListener(new View.OnClickListener(this) {
                    public final jh6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        jh6 jh6Var = this.b;
                        switch (b) {
                            case 0:
                                rh6 rh6Var2 = jh6Var.c;
                                cq0.z0(rh6Var2.q1, rh6Var2.K0, rh6Var2.U1, null);
                                return;
                            case 1:
                                rh6 rh6Var3 = jh6Var.c;
                                cn.g(rh6Var3.X0());
                                rh6Var3.dismiss();
                                return;
                            case 2:
                                cn.g(jh6Var.c.X0());
                                return;
                            default:
                                rh6 rh6Var4 = jh6Var.c;
                                rh6Var4.K2.run();
                                rh6Var4.dismiss();
                                return;
                        }
                    }
                });
                fv6Var.setOnClickListener(new e95(vj6Var, (byte) 22));
                if (rh6Var.f1()) {
                    f81 f81Var = new f81(rh6Var.K0, context, true);
                    f81Var.i(xo6.M0(2131751690, null), false, true);
                    f81Var.setOnClickListener(new View.OnClickListener(this) {
                        public final jh6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            jh6 jh6Var = this.b;
                            switch (b) {
                                case 0:
                                    rh6 rh6Var2 = jh6Var.c;
                                    cq0.z0(rh6Var2.q1, rh6Var2.K0, rh6Var2.U1, null);
                                    return;
                                case 1:
                                    rh6 rh6Var3 = jh6Var.c;
                                    cn.g(rh6Var3.X0());
                                    rh6Var3.dismiss();
                                    return;
                                case 2:
                                    cn.g(jh6Var.c.X0());
                                    return;
                                default:
                                    rh6 rh6Var4 = jh6Var.c;
                                    rh6Var4.K2.run();
                                    rh6Var4.dismiss();
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(rh6Var.A2, mgf.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(f81Var, mgf.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, mgf.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(rh6Var.z2, mgf.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(fv6Var, mgf.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(vj6Var, mgf.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                ph6Var = linearLayout;
                break;
            case 9:
                ph6Var = new mh6(rh6Var, context, rh6Var.K0);
                break;
            default:
                ph6 ph6Var2 = new ph6(rh6Var, context);
                rh6Var.X1 = ph6Var2;
                ph6Var = ph6Var2;
                break;
        }
        return yz6.g(ph6Var, ph6Var, -1, -2);
    }
}
