package defpackage;

import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.Wallet.WalletEngine2;
public final class ti6 implements TextWatcher {
    public final byte a;
    public final Object b;

    public ti6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        byte b;
        mz2 mz2Var;
        boolean z2;
        mz2 mz2Var2;
        ok j;
        String str2;
        ?? r6;
        mz2 mz2Var3;
        mz2 mz2Var4;
        boolean z3;
        boolean z4;
        int i;
        float f;
        String str3;
        boolean z5;
        rfc rfcVar;
        ?? r3;
        ok j2;
        String obj;
        int indexOf;
        rfc rfcVar2;
        int b2;
        az9 az9Var;
        String str4;
        boolean z6;
        boolean z7;
        float f2 = 0.0f;
        int i2 = 4;
        long j3 = 0;
        String str5 = "";
        ?? r13 = 0;
        r13 = null;
        r13 = null;
        r13 = null;
        String str6 = null;
        ok okVar = null;
        int i3 = 1;
        boolean z8 = false;
        switch (this.a) {
            case 0:
                return;
            case 1:
                qj6 qj6Var = (qj6) this.b;
                HashMap hashMap = qj6Var.I;
                ArrayList arrayList = qj6Var.H;
                oj6 oj6Var = qj6Var.a;
                ?? r5 = qj6Var.b;
                if (!qj6Var.L) {
                    qj6Var.L = true;
                    String h = o98.h(oj6Var.getText().toString(), false);
                    oj6Var.setText(h);
                    if (h.length() == 0) {
                        qj6.n(qj6Var, null);
                        r5.setHintText(null);
                        qj6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        if (h.length() > 4) {
                            while (true) {
                                if (i2 >= i3) {
                                    String substring = h.substring(0, i2);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > i3) {
                                            String string = ye7.f1().getString("phone_code_last_matched_".concat(substring), r13);
                                            mz2Var2 = (mz2) bq1.m(i3, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i4 = 0;
                                                while (i4 < size) {
                                                    Object obj2 = arrayList.get(i4);
                                                    i4++;
                                                    r13 = (mz2) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                        mz2Var2 = r13;
                                                    }
                                                }
                                            }
                                        } else {
                                            mz2Var2 = (mz2) list.get(0);
                                        }
                                    } else {
                                        mz2Var2 = r13;
                                    }
                                    if (mz2Var2 != null) {
                                        oj6Var.setText(substring);
                                        str = h.substring(i2) + r5.getText().toString();
                                        h = substring;
                                        z = true;
                                    } else {
                                        i2--;
                                        r13 = 0;
                                        i3 = 1;
                                    }
                                } else {
                                    z = false;
                                    str = null;
                                }
                            }
                            if (!z) {
                                str = h.substring(1) + r5.getText().toString();
                                h = h.substring(0, 1);
                                oj6Var.setText(h);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        int size2 = arrayList.size();
                        int i5 = 0;
                        int i6 = 0;
                        mz2 mz2Var5 = null;
                        while (i6 < size2) {
                            Object obj3 = arrayList.get(i6);
                            i6++;
                            mz2 mz2Var6 = (mz2) obj3;
                            if (mz2Var6.c.startsWith(h)) {
                                int i7 = i5 + 1;
                                if (mz2Var6.c.equals(h)) {
                                    if (mz2Var5 == null || !mz2Var5.c.equals(mz2Var6.c)) {
                                        i5 = i7;
                                    }
                                    mz2Var5 = mz2Var6;
                                } else {
                                    i5 = i7;
                                }
                            }
                        }
                        if (i5 == 1 && mz2Var5 != null && str == null) {
                            str = h.substring(mz2Var5.c.length()) + r5.getText().toString();
                            h = mz2Var5.c;
                            oj6Var.setText(h);
                        }
                        List list2 = (List) hashMap.get(h);
                        if (list2 == null) {
                            b = 0;
                            mz2Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = ye7.f1().getString("phone_code_last_matched_" + h, null);
                            mz2 mz2Var7 = (mz2) bq1.m(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i8 = 0;
                                while (i8 < size3) {
                                    Object obj4 = arrayList.get(i8);
                                    i8++;
                                    mz2 mz2Var8 = (mz2) obj4;
                                    if (Objects.equals(mz2Var8.d, string2)) {
                                        mz2Var = mz2Var8;
                                        b = 0;
                                    }
                                }
                            }
                            mz2Var = mz2Var7;
                            b = 0;
                        } else {
                            b = 0;
                            mz2Var = (mz2) list2.get(0);
                        }
                        if (mz2Var != null) {
                            qj6Var.K = true;
                            qj6Var.G = mz2Var;
                            qj6Var.u(h, mz2Var);
                            qj6Var.F = b;
                        } else {
                            qj6.n(qj6Var, null);
                            r5.setHintText(null);
                            qj6Var.F = (byte) 2;
                        }
                        if (!z) {
                            oj6Var.setSelection(oj6Var.getText().length());
                        }
                        if (str != null) {
                            r5.requestFocus();
                            r5.setText(str);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    qj6Var.L = z2;
                    return;
                }
                return;
            case 2:
                pk pkVar = pk.a;
                d97 d97Var = (d97) this.b;
                EditTextBoldCursor editTextBoldCursor = d97Var.p1;
                if (editable != null && !editable.toString().isEmpty()) {
                    j = ok.i(editable.toString(), pkVar);
                } else {
                    j = ok.j(0L, pkVar);
                }
                d97Var.H0(j, false, false, true);
                d97Var.o1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 3:
                xn7 xn7Var = (xn7) this.b;
                HashMap hashMap2 = xn7Var.v1;
                ArrayList arrayList2 = xn7Var.u1;
                if (!xn7Var.x1) {
                    xn7Var.x1 = true;
                    String h2 = o98.h(xn7Var.H1.getText().toString(), false);
                    xn7Var.H1.setText(h2);
                    if (h2.length() == 0) {
                        xn7Var.G0(null);
                        xn7Var.J1.setHintText((String) null);
                    } else {
                        if (h2.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring2 = h2.substring(0, i2);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        mz2Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = ye7.f1().getString("phone_code_last_matched_".concat(substring2), null);
                                        mz2Var4 = (mz2) bq1.m(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i9 = 0;
                                            while (true) {
                                                if (i9 < size4) {
                                                    Object obj5 = arrayList2.get(i9);
                                                    i9++;
                                                    mz2 mz2Var9 = (mz2) obj5;
                                                    if (Objects.equals(mz2Var9.d, string3)) {
                                                        mz2Var4 = mz2Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        mz2Var4 = (mz2) list3.get(0);
                                    }
                                    if (mz2Var4 != null) {
                                        xn7Var.H1.setText(substring2);
                                        str2 = h2.substring(i2) + xn7Var.J1.getText().toString();
                                        h2 = substring2;
                                        r6 = true;
                                    } else {
                                        i2--;
                                    }
                                } else {
                                    str2 = null;
                                    r6 = false;
                                }
                            }
                            if (r6 == false) {
                                str2 = h2.substring(1) + xn7Var.J1.getText().toString();
                                wn7 wn7Var = xn7Var.H1;
                                h2 = h2.substring(0, 1);
                                wn7Var.setText(h2);
                            }
                        } else {
                            str2 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        mz2 mz2Var10 = null;
                        int i10 = 0;
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj6 = arrayList2.get(i11);
                            i11++;
                            mz2 mz2Var11 = (mz2) obj6;
                            if (mz2Var11.c.startsWith(h2)) {
                                i10++;
                                if (mz2Var11.c.equals(h2)) {
                                    mz2Var10 = mz2Var11;
                                }
                            }
                        }
                        if (i10 == 1 && mz2Var10 != null && str2 == null) {
                            str2 = h2.substring(mz2Var10.c.length()) + xn7Var.J1.getText().toString();
                            wn7 wn7Var2 = xn7Var.H1;
                            String str7 = mz2Var10.c;
                            wn7Var2.setText(str7);
                            h2 = str7;
                        }
                        List list4 = (List) hashMap2.get(h2);
                        if (list4 == null) {
                            mz2Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = ye7.f1().getString("phone_code_last_matched_" + h2, null);
                            mz2Var3 = (mz2) bq1.m(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i12 = 0;
                                while (true) {
                                    if (i12 < size6) {
                                        Object obj7 = arrayList2.get(i12);
                                        i12++;
                                        mz2 mz2Var12 = (mz2) obj7;
                                        if (Objects.equals(mz2Var12.d, string4)) {
                                            mz2Var3 = mz2Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            mz2Var3 = (mz2) list4.get(0);
                        }
                        if (mz2Var3 != null) {
                            xn7Var.z1 = true;
                            xn7Var.H0(h2, mz2Var3);
                        } else {
                            xn7Var.G0(null);
                            xn7Var.J1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            wn7 wn7Var3 = xn7Var.H1;
                            wn7Var3.setSelection(wn7Var3.getText().length());
                        }
                        if (str2 != null && str2.length() != 0) {
                            xn7Var.J1.requestFocus();
                            xn7Var.J1.setText(str2);
                            wn7 wn7Var4 = xn7Var.J1;
                            wn7Var4.setSelection(wn7Var4.length());
                        }
                    }
                    xn7Var.x1 = false;
                    xn7Var.M0();
                    return;
                }
                return;
            case 4:
                qo7 qo7Var = (qo7) this.b;
                if (qo7Var.M) {
                    qo7Var.F0(editable.toString().trim());
                    return;
                }
                return;
            case 5:
                uv7 uv7Var = (uv7) this.b;
                if (editable != null) {
                    str5 = editable.toString();
                }
                int indexOf2 = str5.indexOf(46);
                if (!uv7Var.w1 && indexOf2 >= 0 && (str5.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str5.length());
                    return;
                }
                if (str5.isEmpty() || ".".equals(str5)) {
                    z8 = true;
                }
                if (!z8) {
                    okVar = ok.i(str5, pk.b);
                }
                if (!z8) {
                    if (okVar == null) {
                        editable.delete(str5.length() - 1, str5.length());
                        return;
                    }
                    j3 = okVar.b;
                }
                uv7Var.E0(j3);
                return;
            case 6:
                o18 o18Var = (o18) this.b;
                if (o18Var.r.length() == 4 && rha.q == 0) {
                    o18Var.n(false);
                    return;
                }
                return;
            case 7:
                qb8 qb8Var = ((sb8) this.b).t0;
                if (qb8Var != null) {
                    qb8Var.l(editable);
                    return;
                }
                return;
            case 8:
                jj8 jj8Var = (jj8) this.b;
                int length = jj8Var.a.getText().length();
                fn0 fn0Var = jj8Var.I;
                int i13 = jj8Var.y;
                if (length > (i13 * 7) / 10) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                fn0Var.a(z3, true);
                fn0 fn0Var2 = jj8Var.J;
                if (length > i13) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                fn0Var2.a(z4, true);
                jj8Var.f.l(Integer.toString(i13 - length), false);
                return;
            case 9:
                uy9 uy9Var = (uy9) this.b;
                ImageView imageView = uy9Var.b;
                wc wcVar = uy9Var.d;
                if (wcVar.length() > 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                if (imageView.getAlpha() == 0.0f) {
                    i3 = 0;
                }
                if (i != i3) {
                    ViewPropertyAnimator animate = imageView.animate();
                    float f3 = 1.0f;
                    if (i != 0) {
                        f2 = 1.0f;
                    }
                    ViewPropertyAnimator duration = animate.alpha(f2).setDuration(150L);
                    if (i != 0) {
                        f = 1.0f;
                    } else {
                        f = 0.1f;
                    }
                    ViewPropertyAnimator scaleX = duration.scaleX(f);
                    if (i == 0) {
                        f3 = 0.1f;
                    }
                    scaleX.scaleY(f3).start();
                }
                uy9Var.a(wcVar.getText().toString());
                return;
            case 10:
                return;
            case 11:
                x2a x2aVar = (x2a) this.b;
                pz pzVar = x2aVar.h;
                if (pzVar.getText() != null && hm.J3(pzVar.getText(), null).length() != 0) {
                    str3 = pzVar.getText().toString();
                } else {
                    str3 = null;
                }
                x2aVar.G.v(str3, true, true);
                u3a u3aVar = x2aVar.n;
                if (u3aVar != null) {
                    u3aVar.K1(null);
                    x2aVar.n.L1(TextUtils.isEmpty(str3), true);
                }
                if (pzVar != null) {
                    pzVar.clearAnimation();
                    pzVar.animate().translationX(0.0f).setInterpolator(r53.h).start();
                }
                x2aVar.b(false);
                return;
            case 12:
                ((k4a) this.b).l2 = editable.toString();
                k4a k4aVar = (k4a) this.b;
                if (!k4aVar.U1) {
                    String str8 = k4aVar.q2;
                    String str9 = k4aVar.l2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((k4a) this.b).b1();
                        k4a k4aVar2 = (k4a) this.b;
                        String str10 = k4aVar2.l2;
                        if (str10 != null && str10.length() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        k4aVar2.p2 = z5;
                    }
                    k4a k4aVar3 = (k4a) this.b;
                    String str11 = k4aVar3.B2;
                    String str12 = k4aVar3.l2;
                    if (str12 != null) {
                        str5 = str12;
                    }
                    if (!TextUtils.equals(str11, str5)) {
                        ((k4a) this.b).a1();
                        k4a k4aVar4 = (k4a) this.b;
                        String str13 = k4aVar4.l2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(ye7.t1(((k4a) this.b).a).m4.Q.f)) {
                            z8 = true;
                        }
                        k4aVar4.w2 = z8;
                    }
                    i4a i4aVar = ((k4a) this.b).s2;
                    hm.r(i4aVar);
                    hm.d3(i4aVar, 400L);
                    i4a i4aVar2 = ((k4a) this.b).D2;
                    hm.r(i4aVar2);
                    hm.d3(i4aVar2, 400L);
                }
                ((k4a) this.b).j2.O(true);
                return;
            case 13:
                t5a t5aVar = (t5a) this.b;
                if (!t5aVar.h && (rfcVar = t5aVar.n) != null && editable != null) {
                    rfcVar.a(editable.toString());
                    return;
                }
                return;
            case 14:
                z6a z6aVar = (z6a) this.b;
                EditTextBoldCursor editTextBoldCursor2 = z6aVar.m1;
                if (editable != null && !editable.toString().isEmpty() && !".".equals(editable.toString())) {
                    r3 = false;
                } else {
                    r3 = true;
                }
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                if (r3 == false) {
                    j2 = ok.i(editable.toString(), z6aVar.y1.a);
                } else {
                    j2 = ok.j(0L, z6aVar.y1.a);
                }
                z6aVar.F0(j2, false, false, true);
                z6aVar.l1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                return;
            case 15:
                return;
            case 16:
                tcb tcbVar = (tcb) this.b;
                if (!tcbVar.n && (rfcVar2 = tcbVar.r) != null && editable != null) {
                    rfcVar2.a(editable.toString());
                    return;
                }
                return;
            case 17:
                aib aibVar = (aib) this.b;
                yhb yhbVar = aibVar.c;
                if (yhbVar != null && yhbVar.getVisibility() == 0) {
                    aibVar.e();
                    return;
                }
                return;
            case 18:
                tmb tmbVar = (tmb) this.b;
                if (!tmbVar.y) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    jo joVar = tmbVar.n;
                    if (length2 > 16) {
                        joVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        joVar.setText("");
                    }
                    rfc rfcVar3 = tmbVar.x;
                    if (rfcVar3 != null) {
                        rfcVar3.a(trim);
                    }
                    s67 s67Var = tmbVar.r;
                    if (s67Var != null) {
                        s67Var.M1 = true;
                        tmbVar.d.z3(s67Var, null, false, false, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                aub aubVar = (aub) this.b;
                if (!aubVar.I) {
                    if (aubVar.a.length() > 0) {
                        String str14 = "https://" + aubVar.getMessagesController().N2 + "/addtheme/" + ((Object) aubVar.a.getText());
                        String a0 = nd6.a0("ThemeHelpLink", null, 2131743802, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, aubVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        aubVar.d.setText(TextUtils.concat(aubVar.H, "\n\n", spannableStringBuilder));
                        return;
                    }
                    aubVar.d.setText(aubVar.H);
                    return;
                }
                return;
            case 20:
                String trim2 = editable.toString().trim();
                y0c y0cVar = (y0c) this.b;
                String str15 = y0cVar.n;
                if (trim2.length() > 0) {
                    str5 = trim2.substring(0, 1).toUpperCase();
                    y0cVar.n = str5;
                } else {
                    y0cVar.n = "";
                }
                if (!str15.equals(str5)) {
                    p46 p46Var = new p46(1, null);
                    p46Var.a(y0cVar.n);
                    qd9 qd9Var = y0cVar.w;
                    if (qd9Var != null) {
                        qd9Var.b(p46Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                o3c o3cVar = (o3c) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                o3cVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    o3cVar.M = o3cVar.M.substring(1);
                }
                o3cVar.l(true);
                o3cVar.n();
                return;
            case 22:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                v9c v9cVar = twoStepVerificationActivity.W;
                if (twoStepVerificationActivity.V) {
                    hm.r(v9cVar);
                    v9cVar.run();
                    return;
                }
                return;
            case 23:
                yec yecVar = (yec) this.b;
                String obj8 = yecVar.L.getText().toString();
                zec zecVar = yecVar.M;
                if (zecVar.n1.getAdapter() == null) {
                    b2 = 0;
                } else {
                    b2 = zecVar.n1.getAdapter().b();
                }
                zecVar.H0(obj8);
                if (TextUtils.isEmpty(obj8) && (az9Var = zecVar.n1) != null) {
                    aa9 adapter = az9Var.getAdapter();
                    t99 t99Var = zecVar.p1;
                    if (adapter != t99Var) {
                        az9 az9Var2 = zecVar.n1;
                        az9Var2.X1 = false;
                        az9Var2.Y1 = false;
                        az9Var2.setAdapter(t99Var);
                        az9 az9Var3 = zecVar.n1;
                        az9Var3.X1 = true;
                        az9Var3.Y1 = false;
                        if (b2 == 0) {
                            zecVar.K0(0);
                        }
                    }
                }
                zecVar.u1.setVisibility(0);
                return;
            case 24:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() != 0) {
                    dfc dfcVar = usersSelectActivity.h;
                    boolean z9 = dfcVar.n;
                    if (!z9) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z9) {
                            dfcVar.n = true;
                            dfcVar.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(nd6.M0(2131747866, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    return;
                }
                usersSelectActivity.O = false;
                usersSelectActivity.N = false;
                dfc dfcVar2 = usersSelectActivity.h;
                if (dfcVar2.n) {
                    dfcVar2.n = false;
                    dfcVar2.f();
                }
                usersSelectActivity.h.L(null);
                usersSelectActivity.d.setFastScrollVisible(true);
                usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                usersSelectActivity.f.d.setText(nd6.M0(2131747922, null));
                return;
            case 25:
                wqc wqcVar = (wqc) this.b;
                wqcVar.n = editable.toString();
                oqc oqcVar = wqcVar.L;
                if (oqcVar != null) {
                    oqcVar.invalidate();
                    return;
                }
                return;
            case 26:
                return;
            case 27:
                ((jxc) this.b).C0();
                return;
            case 28:
                final rxc rxcVar = (rxc) this.b;
                ArrayList arrayList3 = rxcVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = rxcVar.L;
                if (runnable != null) {
                    hm.r(runnable);
                    rxcVar.L = null;
                }
                if (rxcVar.F != 0) {
                    rxcVar.getConnectionsManager().cancelRequest(rxcVar.F, true);
                    rxcVar.F = 0;
                }
                if (WalletEngine2.isValidRecipientAddress(trim3)) {
                    str4 = trim3;
                } else {
                    str4 = null;
                }
                rxcVar.y = str4;
                if (str4 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str6 = lowerCase2;
                    }
                }
                rxcVar.E = str6;
                final int i14 = rxcVar.K + 1;
                rxcVar.K = i14;
                if (!TextUtils.isEmpty(trim3) && rxcVar.y == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                rxcVar.M = z6;
                rxcVar.x.g(null, true, false, false, false, 0L, false, 0, i14);
                c61 c61Var = rxcVar.a0;
                if (c61Var != null) {
                    if (rxcVar.y != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    c61Var.setEnabled(z7);
                }
                if (!TextUtils.isEmpty(trim3) && rxcVar.y == null && rxcVar.E == null) {
                    rxcVar.j0(trim3);
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r4;
                            rxc rxcVar2 = rxcVar;
                            switch (b3) {
                                case 0:
                                    rxcVar2.g0(i14, trim3);
                                    return;
                                default:
                                    rxcVar2.L = null;
                                    ky9 ky9Var = rxcVar2.x;
                                    int i15 = i14;
                                    ky9Var.h(trim3, true, false, false, false, false, 0L, false, 0, i15, 0L, new fwc(rxcVar2, i15, (byte) 1));
                                    return;
                            }
                        }
                    };
                    rxcVar.L = runnable2;
                    hm.d3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    rxcVar.a.g3.O(true);
                    final String str16 = rxcVar.E;
                    if (str16 != null) {
                        Runnable runnable3 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                rxc rxcVar2 = rxcVar;
                                switch (b3) {
                                    case 0:
                                        rxcVar2.g0(i14, str16);
                                        return;
                                    default:
                                        rxcVar2.L = null;
                                        ky9 ky9Var = rxcVar2.x;
                                        int i15 = i14;
                                        ky9Var.h(str16, true, false, false, false, false, 0L, false, 0, i15, 0L, new fwc(rxcVar2, i15, (byte) 1));
                                        return;
                                }
                            }
                        };
                        rxcVar.L = runnable3;
                        hm.d3(runnable3, 300L);
                    }
                }
                rxcVar.p0(true);
                return;
            default:
                eyc eycVar = (eyc) this.b;
                if (eycVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && eycVar.b()) {
                    eycVar.setError(false);
                }
                eycVar.e();
                eycVar.d();
                if (eycVar.a.hasFocus()) {
                    eycVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = eycVar.f;
                if (runnable4 != null) {
                    runnable4.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vi6 vi6Var = (vi6) obj;
                hi6 hi6Var = vi6Var.u0;
                if (vi6Var.t0) {
                    vi6Var.removeCallbacks(hi6Var);
                    hi6Var.run();
                    return;
                }
                return;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return;
            case 6:
                o18 o18Var = (o18) obj;
                LinkedList linkedList = o18Var.W;
                LinkedList linkedList2 = o18Var.V;
                Drawable drawable = o18Var.a;
                if (drawable instanceof lj7) {
                    lj7 lj7Var = (lj7) drawable;
                    lj7Var.C = null;
                    lj7Var.x();
                    float f = lj7Var.h;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        lj7Var.v(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        lj7Var.w();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            o18Var.a(lj7Var);
                            return;
                        }
                        linkedList2.offer(new tt6(this, z, lj7Var, (byte) 7));
                        linkedList.offer(Boolean.valueOf(z));
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i5 = 0; i5 < linkedList2.size(); i5++) {
                            Runnable runnable = (Runnable) linkedList2.get(i5);
                            if (((Boolean) linkedList.get(i5)).booleanValue() != z) {
                                arrayList.add(runnable);
                                arrayList2.add(Integer.valueOf(i5));
                            }
                        }
                        int size = arrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = arrayList.get(i6);
                            i6++;
                            linkedList2.remove((Runnable) obj2);
                        }
                        int size2 = arrayList2.size();
                        while (i4 < size2) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            int intValue = ((Integer) obj3).intValue();
                            if (intValue < linkedList.size()) {
                                linkedList.remove(intValue);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            default:
                return;
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
        int i4 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return;
            case 10:
                SearchView searchView = (SearchView) obj;
                Editable text = searchView.G.getText();
                searchView.p0 = text;
                boolean isEmpty = TextUtils.isEmpty(text);
                searchView.u(!isEmpty);
                if (searchView.o0 && !searchView.h0 && isEmpty) {
                    searchView.L.setVisibility(8);
                } else {
                    i4 = 8;
                }
                searchView.N.setVisibility(i4);
                searchView.q();
                searchView.t();
                charSequence.toString();
                return;
            case 11:
            case 12:
            case 13:
            case 14:
                return;
            case 15:
                eoa eoaVar = (eoa) obj;
                eoaVar.n();
                n7 k = eoa.k(eoaVar);
                if (k != null) {
                    k.l(eoaVar.s);
                    return;
                }
                return;
            case 16:
            case 17:
            case 18:
                return;
            case 19:
                aub aubVar = (aub) obj;
                if (!aubVar.G) {
                    aubVar.Z(aubVar.a.getText().toString(), false);
                    return;
                }
                return;
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                return;
            case 26:
                ((jsc) obj).a(charSequence.toString());
                return;
            case 27:
            case 28:
            default:
                return;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(Editable editable) {
    }

    private final void d(Editable editable) {
    }

    private final void A(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void B(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void C(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void D(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void E(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void F(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void G(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void H(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void I(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void J(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void K(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void L(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void M(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void N(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void O(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void P(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void R(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void S(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void T(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void U(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void V(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void W(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void X(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Z(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void a0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void g(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void h(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void i(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void j(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void k(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void l(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void m(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void n(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void o(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void p(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void r(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void s(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void t(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void u(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void v(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void w(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void x(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void z(int i, int i2, int i3, CharSequence charSequence) {
    }
}
