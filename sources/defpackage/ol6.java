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
public final class ol6 implements TextWatcher {
    public final byte a;
    public final Object b;

    public ol6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        byte b;
        d03 d03Var;
        boolean z2;
        d03 d03Var2;
        vj j;
        String str2;
        ?? r6;
        d03 d03Var3;
        d03 d03Var4;
        boolean z3;
        boolean z4;
        int i;
        float f;
        String str3;
        boolean z5;
        pic picVar;
        ?? r3;
        vj j2;
        String obj;
        int indexOf;
        pic picVar2;
        int b2;
        r1a r1aVar;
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
        vj vjVar = null;
        int i3 = 1;
        boolean z8 = false;
        switch (this.a) {
            case 0:
                ql6 ql6Var = (ql6) this.b;
                HashMap hashMap = ql6Var.I;
                ArrayList arrayList = ql6Var.H;
                nl6 nl6Var = ql6Var.a;
                ?? r5 = ql6Var.b;
                if (!ql6Var.L) {
                    ql6Var.L = true;
                    String i4 = ec8.i(nl6Var.getText().toString(), false);
                    nl6Var.setText(i4);
                    if (i4.length() == 0) {
                        ql6.n(ql6Var, null);
                        r5.setHintText(null);
                        ql6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        if (i4.length() > 4) {
                            while (true) {
                                if (i2 >= i3) {
                                    String substring = i4.substring(0, i2);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > i3) {
                                            String string = yg7.e1().getString("phone_code_last_matched_".concat(substring), r13);
                                            d03Var2 = (d03) cq1.m(i3, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i5 = 0;
                                                while (i5 < size) {
                                                    Object obj2 = arrayList.get(i5);
                                                    i5++;
                                                    r13 = (d03) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                        d03Var2 = r13;
                                                    }
                                                }
                                            }
                                        } else {
                                            d03Var2 = (d03) list.get(0);
                                        }
                                    } else {
                                        d03Var2 = r13;
                                    }
                                    if (d03Var2 != null) {
                                        nl6Var.setText(substring);
                                        str = i4.substring(i2) + r5.getText().toString();
                                        i4 = substring;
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
                                str = i4.substring(1) + r5.getText().toString();
                                i4 = i4.substring(0, 1);
                                nl6Var.setText(i4);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        int size2 = arrayList.size();
                        int i6 = 0;
                        int i7 = 0;
                        d03 d03Var5 = null;
                        while (i7 < size2) {
                            Object obj3 = arrayList.get(i7);
                            i7++;
                            d03 d03Var6 = (d03) obj3;
                            if (d03Var6.c.startsWith(i4)) {
                                int i8 = i6 + 1;
                                if (d03Var6.c.equals(i4)) {
                                    if (d03Var5 == null || !d03Var5.c.equals(d03Var6.c)) {
                                        i6 = i8;
                                    }
                                    d03Var5 = d03Var6;
                                } else {
                                    i6 = i8;
                                }
                            }
                        }
                        if (i6 == 1 && d03Var5 != null && str == null) {
                            str = i4.substring(d03Var5.c.length()) + r5.getText().toString();
                            i4 = d03Var5.c;
                            nl6Var.setText(i4);
                        }
                        List list2 = (List) hashMap.get(i4);
                        if (list2 == null) {
                            b = 0;
                            d03Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = yg7.e1().getString("phone_code_last_matched_" + i4, null);
                            d03 d03Var7 = (d03) cq1.m(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i9 = 0;
                                while (i9 < size3) {
                                    Object obj4 = arrayList.get(i9);
                                    i9++;
                                    d03 d03Var8 = (d03) obj4;
                                    if (Objects.equals(d03Var8.d, string2)) {
                                        d03Var = d03Var8;
                                        b = 0;
                                    }
                                }
                            }
                            d03Var = d03Var7;
                            b = 0;
                        } else {
                            b = 0;
                            d03Var = (d03) list2.get(0);
                        }
                        if (d03Var != null) {
                            ql6Var.K = true;
                            ql6Var.G = d03Var;
                            ql6Var.u(i4, d03Var);
                            ql6Var.F = b;
                        } else {
                            ql6.n(ql6Var, null);
                            r5.setHintText(null);
                            ql6Var.F = (byte) 2;
                        }
                        if (!z) {
                            nl6Var.setSelection(nl6Var.getText().length());
                        }
                        if (str != null) {
                            r5.requestFocus();
                            r5.setText(str);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    ql6Var.L = z2;
                    return;
                }
                return;
            case 1:
                wj wjVar = wj.a;
                cb7 cb7Var = (cb7) this.b;
                EditTextBoldCursor editTextBoldCursor = cb7Var.l1;
                if (editable != null && !editable.toString().isEmpty()) {
                    j = vj.i(editable.toString(), wjVar);
                } else {
                    j = vj.j(0L, wjVar);
                }
                cb7Var.B0(j, false, false, true);
                cb7Var.k1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 2:
                tp7 tp7Var = (tp7) this.b;
                HashMap hashMap2 = tp7Var.r1;
                ArrayList arrayList2 = tp7Var.q1;
                if (!tp7Var.t1) {
                    tp7Var.t1 = true;
                    String i10 = ec8.i(tp7Var.D1.getText().toString(), false);
                    tp7Var.D1.setText(i10);
                    if (i10.length() == 0) {
                        tp7Var.A0(null);
                        tp7Var.F1.setHintText((String) null);
                    } else {
                        if (i10.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring2 = i10.substring(0, i2);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        d03Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = yg7.e1().getString("phone_code_last_matched_".concat(substring2), null);
                                        d03Var4 = (d03) cq1.m(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i11 = 0;
                                            while (true) {
                                                if (i11 < size4) {
                                                    Object obj5 = arrayList2.get(i11);
                                                    i11++;
                                                    d03 d03Var9 = (d03) obj5;
                                                    if (Objects.equals(d03Var9.d, string3)) {
                                                        d03Var4 = d03Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        d03Var4 = (d03) list3.get(0);
                                    }
                                    if (d03Var4 != null) {
                                        tp7Var.D1.setText(substring2);
                                        str2 = i10.substring(i2) + tp7Var.F1.getText().toString();
                                        i10 = substring2;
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
                                str2 = i10.substring(1) + tp7Var.F1.getText().toString();
                                sp7 sp7Var = tp7Var.D1;
                                i10 = i10.substring(0, 1);
                                sp7Var.setText(i10);
                            }
                        } else {
                            str2 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        d03 d03Var10 = null;
                        int i12 = 0;
                        int i13 = 0;
                        while (i13 < size5) {
                            Object obj6 = arrayList2.get(i13);
                            i13++;
                            d03 d03Var11 = (d03) obj6;
                            if (d03Var11.c.startsWith(i10)) {
                                i12++;
                                if (d03Var11.c.equals(i10)) {
                                    d03Var10 = d03Var11;
                                }
                            }
                        }
                        if (i12 == 1 && d03Var10 != null && str2 == null) {
                            str2 = i10.substring(d03Var10.c.length()) + tp7Var.F1.getText().toString();
                            sp7 sp7Var2 = tp7Var.D1;
                            String str7 = d03Var10.c;
                            sp7Var2.setText(str7);
                            i10 = str7;
                        }
                        List list4 = (List) hashMap2.get(i10);
                        if (list4 == null) {
                            d03Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = yg7.e1().getString("phone_code_last_matched_" + i10, null);
                            d03Var3 = (d03) cq1.m(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i14 = 0;
                                while (true) {
                                    if (i14 < size6) {
                                        Object obj7 = arrayList2.get(i14);
                                        i14++;
                                        d03 d03Var12 = (d03) obj7;
                                        if (Objects.equals(d03Var12.d, string4)) {
                                            d03Var3 = d03Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            d03Var3 = (d03) list4.get(0);
                        }
                        if (d03Var3 != null) {
                            tp7Var.v1 = true;
                            tp7Var.B0(i10, d03Var3);
                        } else {
                            tp7Var.A0(null);
                            tp7Var.F1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            sp7 sp7Var3 = tp7Var.D1;
                            sp7Var3.setSelection(sp7Var3.getText().length());
                        }
                        if (str2 != null && str2.length() != 0) {
                            tp7Var.F1.requestFocus();
                            tp7Var.F1.setText(str2);
                            sp7 sp7Var4 = tp7Var.F1;
                            sp7Var4.setSelection(sp7Var4.length());
                        }
                    }
                    tp7Var.t1 = false;
                    tp7Var.G0();
                    return;
                }
                return;
            case 3:
                wq7 wq7Var = (wq7) this.b;
                if (wq7Var.N) {
                    wq7Var.j1(editable.toString().trim());
                    return;
                }
                return;
            case 4:
                my7 my7Var = (my7) this.b;
                if (editable != null) {
                    str5 = editable.toString();
                }
                int indexOf2 = str5.indexOf(46);
                if (!my7Var.s1 && indexOf2 >= 0 && (str5.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str5.length());
                    return;
                }
                if (str5.isEmpty() || ".".equals(str5)) {
                    z8 = true;
                }
                if (!z8) {
                    vjVar = vj.i(str5, wj.b);
                }
                if (!z8) {
                    if (vjVar == null) {
                        editable.delete(str5.length() - 1, str5.length());
                        return;
                    }
                    j3 = vjVar.b;
                }
                my7Var.y0(j3);
                return;
            case 5:
                d48 d48Var = (d48) this.b;
                if (d48Var.r.length() == 4 && lka.p == 0) {
                    d48Var.n(false);
                    return;
                }
                return;
            case 6:
                he8 he8Var = ((je8) this.b).t0;
                if (he8Var != null) {
                    he8Var.j(editable);
                    return;
                }
                return;
            case 7:
                cm8 cm8Var = (cm8) this.b;
                int length = cm8Var.a.getText().length();
                cn0 cn0Var = cm8Var.I;
                int i15 = cm8Var.y;
                if (length > (i15 * 7) / 10) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                cn0Var.a(z3, true);
                cn0 cn0Var2 = cm8Var.J;
                if (length > i15) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                cn0Var2.a(z4, true);
                cm8Var.f.l(Integer.toString(i15 - length), false);
                return;
            case 8:
                m1a m1aVar = (m1a) this.b;
                ImageView imageView = m1aVar.b;
                vt0 vt0Var = m1aVar.d;
                if (vt0Var.length() > 0) {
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
                m1aVar.a(vt0Var.getText().toString());
                return;
            case 9:
                return;
            case 10:
                o5a o5aVar = (o5a) this.b;
                oz ozVar = o5aVar.h;
                if (ozVar.getText() != null && ol.K3(ozVar.getText(), null).length() != 0) {
                    str3 = ozVar.getText().toString();
                } else {
                    str3 = null;
                }
                o5aVar.G.v(str3, true, true);
                l6a l6aVar = o5aVar.n;
                if (l6aVar != null) {
                    l6aVar.P1(null);
                    o5aVar.n.Q1(TextUtils.isEmpty(str3), true);
                }
                if (ozVar != null) {
                    ozVar.clearAnimation();
                    ozVar.animate().translationX(0.0f).setInterpolator(j63.h).start();
                }
                o5aVar.b(false);
                return;
            case 11:
                ((b7a) this.b).h2 = editable.toString();
                b7a b7aVar = (b7a) this.b;
                if (!b7aVar.Q1) {
                    String str8 = b7aVar.m2;
                    String str9 = b7aVar.h2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((b7a) this.b).V0();
                        b7a b7aVar2 = (b7a) this.b;
                        String str10 = b7aVar2.h2;
                        if (str10 != null && str10.length() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        b7aVar2.l2 = z5;
                    }
                    b7a b7aVar3 = (b7a) this.b;
                    String str11 = b7aVar3.x2;
                    String str12 = b7aVar3.h2;
                    if (str12 != null) {
                        str5 = str12;
                    }
                    if (!TextUtils.equals(str11, str5)) {
                        ((b7a) this.b).U0();
                        b7a b7aVar4 = (b7a) this.b;
                        String str13 = b7aVar4.h2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(yg7.s1(((b7a) this.b).a).l4.R.f)) {
                            z8 = true;
                        }
                        b7aVar4.s2 = z8;
                    }
                    z6a z6aVar = ((b7a) this.b).o2;
                    ol.r(z6aVar);
                    ol.e3(z6aVar, 400L);
                    z6a z6aVar2 = ((b7a) this.b).z2;
                    ol.r(z6aVar2);
                    ol.e3(z6aVar2, 400L);
                }
                ((b7a) this.b).f2.O(true);
                return;
            case 12:
                l8a l8aVar = (l8a) this.b;
                if (!l8aVar.h && (picVar = l8aVar.n) != null && editable != null) {
                    picVar.a(editable.toString());
                    return;
                }
                return;
            case 13:
                r9a r9aVar = (r9a) this.b;
                EditTextBoldCursor editTextBoldCursor2 = r9aVar.i1;
                if (editable != null && !editable.toString().isEmpty() && !".".equals(editable.toString())) {
                    r3 = false;
                } else {
                    r3 = true;
                }
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                if (r3 == false) {
                    j2 = vj.i(editable.toString(), r9aVar.u1.a);
                } else {
                    j2 = vj.j(0L, r9aVar.u1.a);
                }
                r9aVar.z0(j2, false, false, true);
                r9aVar.h1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                return;
            case 14:
                return;
            case 15:
                ofb ofbVar = (ofb) this.b;
                if (!ofbVar.n && (picVar2 = ofbVar.r) != null && editable != null) {
                    picVar2.a(editable.toString());
                    return;
                }
                return;
            case 16:
                vkb vkbVar = (vkb) this.b;
                tkb tkbVar = vkbVar.c;
                if (tkbVar != null && tkbVar.getVisibility() == 0) {
                    vkbVar.e();
                    return;
                }
                return;
            case 17:
                opb opbVar = (opb) this.b;
                if (!opbVar.y) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    un unVar = opbVar.n;
                    if (length2 > 16) {
                        unVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        unVar.setText("");
                    }
                    pic picVar3 = opbVar.x;
                    if (picVar3 != null) {
                        picVar3.a(trim);
                    }
                    s87 s87Var = opbVar.r;
                    if (s87Var != null) {
                        s87Var.M1 = true;
                        opbVar.d.z3(s87Var, null, false, false, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                uwb uwbVar = (uwb) this.b;
                if (!uwbVar.I) {
                    if (uwbVar.a.length() > 0) {
                        String str14 = "https://" + uwbVar.getMessagesController().N2 + "/addtheme/" + ((Object) uwbVar.a.getText());
                        String a0 = of6.a0("ThemeHelpLink", null, 2131743820, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, uwbVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        uwbVar.d.setText(TextUtils.concat(uwbVar.H, "\n\n", spannableStringBuilder));
                        return;
                    }
                    uwbVar.d.setText(uwbVar.H);
                    return;
                }
                return;
            case 19:
                String trim2 = editable.toString().trim();
                v3c v3cVar = (v3c) this.b;
                String str15 = v3cVar.n;
                if (trim2.length() > 0) {
                    str5 = trim2.substring(0, 1).toUpperCase();
                    v3cVar.n = str5;
                } else {
                    v3cVar.n = "";
                }
                if (!str15.equals(str5)) {
                    o66 o66Var = new o66(1, null);
                    o66Var.a(v3cVar.n);
                    hg9 hg9Var = v3cVar.w;
                    if (hg9Var != null) {
                        hg9Var.b(o66Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                k6c k6cVar = (k6c) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                k6cVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    k6cVar.M = k6cVar.M.substring(1);
                }
                k6cVar.l(true);
                k6cVar.n();
                return;
            case 21:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                tcc tccVar = twoStepVerificationActivity.W;
                if (twoStepVerificationActivity.V) {
                    ol.r(tccVar);
                    tccVar.run();
                    return;
                }
                return;
            case 22:
                whc whcVar = (whc) this.b;
                String obj8 = whcVar.L.getText().toString();
                xhc xhcVar = whcVar.M;
                if (xhcVar.j1.getAdapter() == null) {
                    b2 = 0;
                } else {
                    b2 = xhcVar.j1.getAdapter().b();
                }
                xhcVar.B0(obj8);
                if (TextUtils.isEmpty(obj8) && (r1aVar = xhcVar.j1) != null) {
                    rc9 adapter = r1aVar.getAdapter();
                    kc9 kc9Var = xhcVar.l1;
                    if (adapter != kc9Var) {
                        r1a r1aVar2 = xhcVar.j1;
                        r1aVar2.X1 = false;
                        r1aVar2.Y1 = false;
                        r1aVar2.setAdapter(kc9Var);
                        r1a r1aVar3 = xhcVar.j1;
                        r1aVar3.X1 = true;
                        r1aVar3.Y1 = false;
                        if (b2 == 0) {
                            xhcVar.E0(0);
                        }
                    }
                }
                xhcVar.q1.setVisibility(0);
                return;
            case 23:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() != 0) {
                    bic bicVar = usersSelectActivity.h;
                    boolean z9 = bicVar.n;
                    if (!z9) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z9) {
                            bicVar.n = true;
                            bicVar.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(of6.M0(2131747885, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    return;
                }
                usersSelectActivity.O = false;
                usersSelectActivity.N = false;
                bic bicVar2 = usersSelectActivity.h;
                if (bicVar2.n) {
                    bicVar2.n = false;
                    bicVar2.f();
                }
                usersSelectActivity.h.L(null);
                usersSelectActivity.d.setFastScrollVisible(true);
                usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                usersSelectActivity.f.d.setText(of6.M0(2131747941, null));
                return;
            case 24:
                vtc vtcVar = (vtc) this.b;
                vtcVar.n = editable.toString();
                ntc ntcVar = vtcVar.L;
                if (ntcVar != null) {
                    ntcVar.invalidate();
                    return;
                }
                return;
            case 25:
                return;
            case 26:
                ((j0d) this.b).C0();
                return;
            case 27:
                final r0d r0dVar = (r0d) this.b;
                ArrayList arrayList3 = r0dVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = r0dVar.L;
                if (runnable != null) {
                    ol.r(runnable);
                    r0dVar.L = null;
                }
                if (r0dVar.F != 0) {
                    r0dVar.getConnectionsManager().cancelRequest(r0dVar.F, true);
                    r0dVar.F = 0;
                }
                if (WalletEngine2.isValidRecipientAddress(trim3)) {
                    str4 = trim3;
                } else {
                    str4 = null;
                }
                r0dVar.y = str4;
                if (str4 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str6 = lowerCase2;
                    }
                }
                r0dVar.E = str6;
                final int i16 = r0dVar.K + 1;
                r0dVar.K = i16;
                if (!TextUtils.isEmpty(trim3) && r0dVar.y == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                r0dVar.M = z6;
                r0dVar.x.g(null, true, false, false, false, 0L, false, 0, i16);
                a61 a61Var = r0dVar.a0;
                if (a61Var != null) {
                    if (r0dVar.y != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    a61Var.setEnabled(z7);
                }
                if (!TextUtils.isEmpty(trim3) && r0dVar.y == null && r0dVar.E == null) {
                    r0dVar.j0(trim3);
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r4;
                            r0d r0dVar2 = r0dVar;
                            switch (b3) {
                                case 0:
                                    r0dVar2.g0(i16, trim3);
                                    return;
                                default:
                                    r0dVar2.L = null;
                                    b1a b1aVar = r0dVar2.x;
                                    int i17 = i16;
                                    b1aVar.h(trim3, true, false, false, false, false, 0L, false, 0, i17, 0L, new zwc(r0dVar2, i17, (byte) 3));
                                    return;
                            }
                        }
                    };
                    r0dVar.L = runnable2;
                    ol.e3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    r0dVar.a.g3.O(true);
                    final String str16 = r0dVar.E;
                    if (str16 != null) {
                        Runnable runnable3 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                r0d r0dVar2 = r0dVar;
                                switch (b3) {
                                    case 0:
                                        r0dVar2.g0(i16, str16);
                                        return;
                                    default:
                                        r0dVar2.L = null;
                                        b1a b1aVar = r0dVar2.x;
                                        int i17 = i16;
                                        b1aVar.h(str16, true, false, false, false, false, 0L, false, 0, i17, 0L, new zwc(r0dVar2, i17, (byte) 3));
                                        return;
                                }
                            }
                        };
                        r0dVar.L = runnable3;
                        ol.e3(runnable3, 300L);
                    }
                }
                r0dVar.p0(true);
                return;
            case 28:
                y0d y0dVar = (y0d) this.b;
                if (y0dVar.K && !TextUtils.equals(editable, y0dVar.L)) {
                    y0dVar.K = false;
                }
                y0dVar.q0();
                return;
            default:
                k1d k1dVar = (k1d) this.b;
                if (k1dVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && k1dVar.b()) {
                    k1dVar.setError(false);
                }
                k1dVar.e();
                k1dVar.d();
                if (k1dVar.a.hasFocus()) {
                    k1dVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = k1dVar.f;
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
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                return;
            case 5:
                d48 d48Var = (d48) this.b;
                LinkedList linkedList = d48Var.W;
                LinkedList linkedList2 = d48Var.V;
                Drawable drawable = d48Var.a;
                if (drawable instanceof ml7) {
                    ml7 ml7Var = (ml7) drawable;
                    ml7Var.w = null;
                    ml7Var.z();
                    float f = ml7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        ml7Var.x(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        ml7Var.y();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            d48Var.a(ml7Var);
                            return;
                        }
                        linkedList2.offer(new rv6(this, z, ml7Var, (byte) 7));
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
                            Object obj = arrayList.get(i6);
                            i6++;
                            linkedList2.remove((Runnable) obj);
                        }
                        int size2 = arrayList2.size();
                        while (i4 < size2) {
                            Object obj2 = arrayList2.get(i4);
                            i4++;
                            int intValue = ((Integer) obj2).intValue();
                            if (intValue < linkedList.size()) {
                                linkedList.remove(intValue);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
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
        n7 searchListener;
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
                return;
            case 9:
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
            case 10:
            case 11:
            case 12:
            case 13:
                return;
            case 14:
                ara araVar = (ara) obj;
                araVar.s();
                searchListener = araVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(araVar.s);
                    return;
                }
                return;
            case 15:
            case 16:
            case 17:
                return;
            case 18:
                uwb uwbVar = (uwb) obj;
                if (!uwbVar.G) {
                    uwbVar.Z(uwbVar.a.getText().toString(), false);
                    return;
                }
                return;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
                return;
            case 25:
                ((jvc) obj).a(charSequence.toString());
                return;
            case 26:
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

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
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
