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
public final class fm6 implements TextWatcher {
    public final byte a;
    public final Object b;

    public fm6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        byte b;
        i03 i03Var;
        boolean z2;
        i03 i03Var2;
        ck j;
        String str2;
        ?? r6;
        i03 i03Var3;
        i03 i03Var4;
        boolean z3;
        boolean z4;
        int i;
        float f;
        String str3;
        boolean z5;
        mkc mkcVar;
        ?? r3;
        ck j2;
        String obj;
        int indexOf;
        mkc mkcVar2;
        int b2;
        j3a j3aVar;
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
        ck ckVar = null;
        int i3 = 1;
        boolean z8 = false;
        switch (this.a) {
            case 0:
                hm6 hm6Var = (hm6) this.b;
                HashMap hashMap = hm6Var.I;
                ArrayList arrayList = hm6Var.H;
                em6 em6Var = hm6Var.a;
                ?? r5 = hm6Var.b;
                if (!hm6Var.L) {
                    hm6Var.L = true;
                    String i4 = ud8.i(em6Var.getText().toString(), false);
                    em6Var.setText(i4);
                    if (i4.length() == 0) {
                        hm6.n(hm6Var, null);
                        r5.setHintText(null);
                        hm6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        if (i4.length() > 4) {
                            while (true) {
                                if (i2 >= i3) {
                                    String substring = i4.substring(0, i2);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > i3) {
                                            String string = qh7.e1().getString("phone_code_last_matched_".concat(substring), r13);
                                            i03Var2 = (i03) iq1.o(i3, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i5 = 0;
                                                while (i5 < size) {
                                                    Object obj2 = arrayList.get(i5);
                                                    i5++;
                                                    r13 = (i03) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                        i03Var2 = r13;
                                                    }
                                                }
                                            }
                                        } else {
                                            i03Var2 = (i03) list.get(0);
                                        }
                                    } else {
                                        i03Var2 = r13;
                                    }
                                    if (i03Var2 != null) {
                                        em6Var.setText(substring);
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
                                em6Var.setText(i4);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        int size2 = arrayList.size();
                        int i6 = 0;
                        int i7 = 0;
                        i03 i03Var5 = null;
                        while (i7 < size2) {
                            Object obj3 = arrayList.get(i7);
                            i7++;
                            i03 i03Var6 = (i03) obj3;
                            if (i03Var6.c.startsWith(i4)) {
                                int i8 = i6 + 1;
                                if (i03Var6.c.equals(i4)) {
                                    if (i03Var5 == null || !i03Var5.c.equals(i03Var6.c)) {
                                        i6 = i8;
                                    }
                                    i03Var5 = i03Var6;
                                } else {
                                    i6 = i8;
                                }
                            }
                        }
                        if (i6 == 1 && i03Var5 != null && str == null) {
                            str = i4.substring(i03Var5.c.length()) + r5.getText().toString();
                            i4 = i03Var5.c;
                            em6Var.setText(i4);
                        }
                        List list2 = (List) hashMap.get(i4);
                        if (list2 == null) {
                            b = 0;
                            i03Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = qh7.e1().getString("phone_code_last_matched_" + i4, null);
                            i03 i03Var7 = (i03) iq1.o(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i9 = 0;
                                while (i9 < size3) {
                                    Object obj4 = arrayList.get(i9);
                                    i9++;
                                    i03 i03Var8 = (i03) obj4;
                                    if (Objects.equals(i03Var8.d, string2)) {
                                        i03Var = i03Var8;
                                        b = 0;
                                    }
                                }
                            }
                            i03Var = i03Var7;
                            b = 0;
                        } else {
                            b = 0;
                            i03Var = (i03) list2.get(0);
                        }
                        if (i03Var != null) {
                            hm6Var.K = true;
                            hm6Var.G = i03Var;
                            hm6Var.u(i4, i03Var);
                            hm6Var.F = b;
                        } else {
                            hm6.n(hm6Var, null);
                            r5.setHintText(null);
                            hm6Var.F = (byte) 2;
                        }
                        if (!z) {
                            em6Var.setSelection(em6Var.getText().length());
                        }
                        if (str != null) {
                            r5.requestFocus();
                            r5.setText(str);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    hm6Var.L = z2;
                    return;
                }
                return;
            case 1:
                dk dkVar = dk.a;
                vb7 vb7Var = (vb7) this.b;
                EditTextBoldCursor editTextBoldCursor = vb7Var.l1;
                if (editable != null && !editable.toString().isEmpty()) {
                    j = ck.i(editable.toString(), dkVar);
                } else {
                    j = ck.j(0L, dkVar);
                }
                vb7Var.B0(j, false, false, true);
                vb7Var.k1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 2:
                kq7 kq7Var = (kq7) this.b;
                HashMap hashMap2 = kq7Var.r1;
                ArrayList arrayList2 = kq7Var.q1;
                if (!kq7Var.t1) {
                    kq7Var.t1 = true;
                    String i10 = ud8.i(kq7Var.D1.getText().toString(), false);
                    kq7Var.D1.setText(i10);
                    if (i10.length() == 0) {
                        kq7Var.A0(null);
                        kq7Var.F1.setHintText((String) null);
                    } else {
                        if (i10.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring2 = i10.substring(0, i2);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        i03Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = qh7.e1().getString("phone_code_last_matched_".concat(substring2), null);
                                        i03Var4 = (i03) iq1.o(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i11 = 0;
                                            while (true) {
                                                if (i11 < size4) {
                                                    Object obj5 = arrayList2.get(i11);
                                                    i11++;
                                                    i03 i03Var9 = (i03) obj5;
                                                    if (Objects.equals(i03Var9.d, string3)) {
                                                        i03Var4 = i03Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        i03Var4 = (i03) list3.get(0);
                                    }
                                    if (i03Var4 != null) {
                                        kq7Var.D1.setText(substring2);
                                        str2 = i10.substring(i2) + kq7Var.F1.getText().toString();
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
                                str2 = i10.substring(1) + kq7Var.F1.getText().toString();
                                jq7 jq7Var = kq7Var.D1;
                                i10 = i10.substring(0, 1);
                                jq7Var.setText(i10);
                            }
                        } else {
                            str2 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        i03 i03Var10 = null;
                        int i12 = 0;
                        int i13 = 0;
                        while (i13 < size5) {
                            Object obj6 = arrayList2.get(i13);
                            i13++;
                            i03 i03Var11 = (i03) obj6;
                            if (i03Var11.c.startsWith(i10)) {
                                i12++;
                                if (i03Var11.c.equals(i10)) {
                                    i03Var10 = i03Var11;
                                }
                            }
                        }
                        if (i12 == 1 && i03Var10 != null && str2 == null) {
                            str2 = i10.substring(i03Var10.c.length()) + kq7Var.F1.getText().toString();
                            jq7 jq7Var2 = kq7Var.D1;
                            String str7 = i03Var10.c;
                            jq7Var2.setText(str7);
                            i10 = str7;
                        }
                        List list4 = (List) hashMap2.get(i10);
                        if (list4 == null) {
                            i03Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = qh7.e1().getString("phone_code_last_matched_" + i10, null);
                            i03Var3 = (i03) iq1.o(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i14 = 0;
                                while (true) {
                                    if (i14 < size6) {
                                        Object obj7 = arrayList2.get(i14);
                                        i14++;
                                        i03 i03Var12 = (i03) obj7;
                                        if (Objects.equals(i03Var12.d, string4)) {
                                            i03Var3 = i03Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            i03Var3 = (i03) list4.get(0);
                        }
                        if (i03Var3 != null) {
                            kq7Var.v1 = true;
                            kq7Var.B0(i10, i03Var3);
                        } else {
                            kq7Var.A0(null);
                            kq7Var.F1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            jq7 jq7Var3 = kq7Var.D1;
                            jq7Var3.setSelection(jq7Var3.getText().length());
                        }
                        if (str2 != null && str2.length() != 0) {
                            kq7Var.F1.requestFocus();
                            kq7Var.F1.setText(str2);
                            jq7 jq7Var4 = kq7Var.F1;
                            jq7Var4.setSelection(jq7Var4.length());
                        }
                    }
                    kq7Var.t1 = false;
                    kq7Var.G0();
                    return;
                }
                return;
            case 3:
                rr7 rr7Var = (rr7) this.b;
                if (rr7Var.N) {
                    rr7Var.I1(editable.toString().trim());
                    return;
                }
                return;
            case 4:
                c08 c08Var = (c08) this.b;
                if (editable != null) {
                    str5 = editable.toString();
                }
                int indexOf2 = str5.indexOf(46);
                if (!c08Var.s1 && indexOf2 >= 0 && (str5.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str5.length());
                    return;
                }
                if (str5.isEmpty() || ".".equals(str5)) {
                    z8 = true;
                }
                if (!z8) {
                    ckVar = ck.i(str5, dk.b);
                }
                if (!z8) {
                    if (ckVar == null) {
                        editable.delete(str5.length() - 1, str5.length());
                        return;
                    }
                    j3 = ckVar.b;
                }
                c08Var.y0(j3);
                return;
            case 5:
                v58 v58Var = (v58) this.b;
                if (v58Var.r.length() == 4 && fma.q == 0) {
                    v58Var.n(false);
                    return;
                }
                return;
            case 6:
                xf8 xf8Var = ((zf8) this.b).t0;
                if (xf8Var != null) {
                    xf8Var.k(editable);
                    return;
                }
                return;
            case 7:
                rn8 rn8Var = (rn8) this.b;
                int length = rn8Var.a.getText().length();
                in0 in0Var = rn8Var.I;
                int i15 = rn8Var.y;
                if (length > (i15 * 7) / 10) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                in0Var.a(z3, true);
                in0 in0Var2 = rn8Var.J;
                if (length > i15) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                in0Var2.a(z4, true);
                rn8Var.f.l(Integer.toString(i15 - length), false);
                return;
            case 8:
                e3a e3aVar = (e3a) this.b;
                ImageView imageView = e3aVar.b;
                bu0 bu0Var = e3aVar.d;
                if (bu0Var.length() > 0) {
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
                e3aVar.a(bu0Var.getText().toString());
                return;
            case 9:
                return;
            case 10:
                i7a i7aVar = (i7a) this.b;
                uz uzVar = i7aVar.h;
                if (uzVar.getText() != null && ul.L3(uzVar.getText(), null).length() != 0) {
                    str3 = uzVar.getText().toString();
                } else {
                    str3 = null;
                }
                i7aVar.G.v(str3, true, true);
                f8a f8aVar = i7aVar.n;
                if (f8aVar != null) {
                    f8aVar.P1(null);
                    i7aVar.n.Q1(TextUtils.isEmpty(str3), true);
                }
                if (uzVar != null) {
                    uzVar.clearAnimation();
                    uzVar.animate().translationX(0.0f).setInterpolator(n63.h).start();
                }
                i7aVar.b(false);
                return;
            case 11:
                ((v8a) this.b).h2 = editable.toString();
                v8a v8aVar = (v8a) this.b;
                if (!v8aVar.Q1) {
                    String str8 = v8aVar.m2;
                    String str9 = v8aVar.h2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((v8a) this.b).V0();
                        v8a v8aVar2 = (v8a) this.b;
                        String str10 = v8aVar2.h2;
                        if (str10 != null && str10.length() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        v8aVar2.l2 = z5;
                    }
                    v8a v8aVar3 = (v8a) this.b;
                    String str11 = v8aVar3.x2;
                    String str12 = v8aVar3.h2;
                    if (str12 != null) {
                        str5 = str12;
                    }
                    if (!TextUtils.equals(str11, str5)) {
                        ((v8a) this.b).U0();
                        v8a v8aVar4 = (v8a) this.b;
                        String str13 = v8aVar4.h2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(qh7.s1(((v8a) this.b).a).n4.S.f)) {
                            z8 = true;
                        }
                        v8aVar4.s2 = z8;
                    }
                    t8a t8aVar = ((v8a) this.b).o2;
                    ul.r(t8aVar);
                    ul.f3(t8aVar, 400L);
                    t8a t8aVar2 = ((v8a) this.b).z2;
                    ul.r(t8aVar2);
                    ul.f3(t8aVar2, 400L);
                }
                ((v8a) this.b).f2.O(true);
                return;
            case 12:
                eaa eaaVar = (eaa) this.b;
                if (!eaaVar.h && (mkcVar = eaaVar.n) != null && editable != null) {
                    mkcVar.a(editable.toString());
                    return;
                }
                return;
            case 13:
                lba lbaVar = (lba) this.b;
                EditTextBoldCursor editTextBoldCursor2 = lbaVar.i1;
                if (editable != null && !editable.toString().isEmpty() && !".".equals(editable.toString())) {
                    r3 = false;
                } else {
                    r3 = true;
                }
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                if (r3 == false) {
                    j2 = ck.i(editable.toString(), lbaVar.u1.a);
                } else {
                    j2 = ck.j(0L, lbaVar.u1.a);
                }
                lbaVar.z0(j2, false, false, true);
                lbaVar.h1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                return;
            case 14:
                return;
            case 15:
                lhb lhbVar = (lhb) this.b;
                if (!lhbVar.n && (mkcVar2 = lhbVar.r) != null && editable != null) {
                    mkcVar2.a(editable.toString());
                    return;
                }
                return;
            case 16:
                rmb rmbVar = (rmb) this.b;
                pmb pmbVar = rmbVar.c;
                if (pmbVar != null && pmbVar.getVisibility() == 0) {
                    rmbVar.e();
                    return;
                }
                return;
            case 17:
                jrb jrbVar = (jrb) this.b;
                if (!jrbVar.x) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    ao aoVar = jrbVar.h;
                    if (length2 > 16) {
                        aoVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        aoVar.setText("");
                    }
                    mkc mkcVar3 = jrbVar.w;
                    if (mkcVar3 != null) {
                        mkcVar3.a(trim);
                    }
                    k97 k97Var = jrbVar.n;
                    if (k97Var != null) {
                        k97Var.M1 = true;
                        jrbVar.c.w3(k97Var, null, false, false, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                syb sybVar = (syb) this.b;
                if (!sybVar.I) {
                    if (sybVar.a.length() > 0) {
                        String str14 = "https://" + sybVar.getMessagesController().P2 + "/addtheme/" + ((Object) sybVar.a.getText());
                        String a0 = fg6.a0("ThemeHelpLink", null, 2131743776, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, sybVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        sybVar.d.setText(TextUtils.concat(sybVar.H, "\n\n", spannableStringBuilder));
                        return;
                    }
                    sybVar.d.setText(sybVar.H);
                    return;
                }
                return;
            case 19:
                String trim2 = editable.toString().trim();
                r5c r5cVar = (r5c) this.b;
                String str15 = r5cVar.n;
                if (trim2.length() > 0) {
                    str5 = trim2.substring(0, 1).toUpperCase();
                    r5cVar.n = str5;
                } else {
                    r5cVar.n = "";
                }
                if (!str15.equals(str5)) {
                    e76 e76Var = new e76(1, null);
                    e76Var.a(r5cVar.n);
                    yh9 yh9Var = r5cVar.w;
                    if (yh9Var != null) {
                        yh9Var.b(e76Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                f8c f8cVar = (f8c) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                f8cVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    f8cVar.M = f8cVar.M.substring(1);
                }
                f8cVar.l(true);
                f8cVar.n();
                return;
            case 21:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                qec qecVar = twoStepVerificationActivity.W;
                if (twoStepVerificationActivity.V) {
                    ul.r(qecVar);
                    qecVar.run();
                    return;
                }
                return;
            case 22:
                tjc tjcVar = (tjc) this.b;
                String obj8 = tjcVar.L.getText().toString();
                ujc ujcVar = tjcVar.M;
                if (ujcVar.j1.getAdapter() == null) {
                    b2 = 0;
                } else {
                    b2 = ujcVar.j1.getAdapter().b();
                }
                ujcVar.B0(obj8);
                if (TextUtils.isEmpty(obj8) && (j3aVar = ujcVar.j1) != null) {
                    ie9 adapter = j3aVar.getAdapter();
                    be9 be9Var = ujcVar.l1;
                    if (adapter != be9Var) {
                        j3a j3aVar2 = ujcVar.j1;
                        j3aVar2.X1 = false;
                        j3aVar2.Y1 = false;
                        j3aVar2.setAdapter(be9Var);
                        j3a j3aVar3 = ujcVar.j1;
                        j3aVar3.X1 = true;
                        j3aVar3.Y1 = false;
                        if (b2 == 0) {
                            ujcVar.E0(0);
                        }
                    }
                }
                ujcVar.q1.setVisibility(0);
                return;
            case 23:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() != 0) {
                    yjc yjcVar = usersSelectActivity.h;
                    boolean z9 = yjcVar.n;
                    if (!z9) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z9) {
                            yjcVar.n = true;
                            yjcVar.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(fg6.M0(2131747846, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    return;
                }
                usersSelectActivity.O = false;
                usersSelectActivity.N = false;
                yjc yjcVar2 = usersSelectActivity.h;
                if (yjcVar2.n) {
                    yjcVar2.n = false;
                    yjcVar2.f();
                }
                usersSelectActivity.h.L(null);
                usersSelectActivity.d.setFastScrollVisible(true);
                usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                usersSelectActivity.f.d.setText(fg6.M0(2131747902, null));
                return;
            case 24:
                svc svcVar = (svc) this.b;
                svcVar.n = editable.toString();
                kvc kvcVar = svcVar.L;
                if (kvcVar != null) {
                    kvcVar.invalidate();
                    return;
                }
                return;
            case 25:
                return;
            case 26:
                ((e2d) this.b).C0();
                return;
            case 27:
                final m2d m2dVar = (m2d) this.b;
                ArrayList arrayList3 = m2dVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = m2dVar.L;
                if (runnable != null) {
                    ul.r(runnable);
                    m2dVar.L = null;
                }
                if (m2dVar.F != 0) {
                    m2dVar.getConnectionsManager().cancelRequest(m2dVar.F, true);
                    m2dVar.F = 0;
                }
                if (WalletEngine2.isValidRecipientAddress(trim3)) {
                    str4 = trim3;
                } else {
                    str4 = null;
                }
                m2dVar.y = str4;
                if (str4 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str6 = lowerCase2;
                    }
                }
                m2dVar.E = str6;
                final int i16 = m2dVar.K + 1;
                m2dVar.K = i16;
                if (!TextUtils.isEmpty(trim3) && m2dVar.y == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                m2dVar.M = z6;
                m2dVar.x.g(null, true, false, false, false, 0L, false, 0, i16);
                g61 g61Var = m2dVar.a0;
                if (g61Var != null) {
                    if (m2dVar.y != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    g61Var.setEnabled(z7);
                }
                if (!TextUtils.isEmpty(trim3) && m2dVar.y == null && m2dVar.E == null) {
                    m2dVar.j0(trim3);
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r4;
                            m2d m2dVar2 = m2dVar;
                            switch (b3) {
                                case 0:
                                    m2dVar2.g0(i16, trim3);
                                    return;
                                default:
                                    m2dVar2.L = null;
                                    u2a u2aVar = m2dVar2.x;
                                    int i17 = i16;
                                    u2aVar.h(trim3, true, false, false, false, false, 0L, false, 0, i17, 0L, new lqc(m2dVar2, i17, (byte) 6));
                                    return;
                            }
                        }
                    };
                    m2dVar.L = runnable2;
                    ul.f3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    m2dVar.a.h3.O(true);
                    final String str16 = m2dVar.E;
                    if (str16 != null) {
                        Runnable runnable3 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                m2d m2dVar2 = m2dVar;
                                switch (b3) {
                                    case 0:
                                        m2dVar2.g0(i16, str16);
                                        return;
                                    default:
                                        m2dVar2.L = null;
                                        u2a u2aVar = m2dVar2.x;
                                        int i17 = i16;
                                        u2aVar.h(str16, true, false, false, false, false, 0L, false, 0, i17, 0L, new lqc(m2dVar2, i17, (byte) 6));
                                        return;
                                }
                            }
                        };
                        m2dVar.L = runnable3;
                        ul.f3(runnable3, 300L);
                    }
                }
                m2dVar.p0(true);
                return;
            case 28:
                u2d u2dVar = (u2d) this.b;
                if (u2dVar.K && !TextUtils.equals(editable, u2dVar.L)) {
                    u2dVar.K = false;
                }
                u2dVar.q0();
                return;
            default:
                i3d i3dVar = (i3d) this.b;
                if (i3dVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && i3dVar.b()) {
                    i3dVar.setError(false);
                }
                i3dVar.e();
                i3dVar.d();
                if (i3dVar.a.hasFocus()) {
                    i3dVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = i3dVar.f;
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
                v58 v58Var = (v58) this.b;
                LinkedList linkedList = v58Var.W;
                LinkedList linkedList2 = v58Var.V;
                Drawable drawable = v58Var.a;
                if (drawable instanceof em7) {
                    em7 em7Var = (em7) drawable;
                    em7Var.A = null;
                    em7Var.z();
                    float f = em7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        em7Var.x(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        em7Var.y();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            v58Var.a(em7Var);
                            return;
                        }
                        linkedList2.offer(new jw6(this, z, em7Var, (byte) 8));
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
        p7 searchListener;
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
                ata ataVar = (ata) obj;
                ataVar.t();
                searchListener = ataVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(ataVar.s);
                    return;
                }
                return;
            case 15:
            case 16:
            case 17:
                return;
            case 18:
                syb sybVar = (syb) obj;
                if (!sybVar.G) {
                    sybVar.Z(sybVar.a.getText().toString(), false);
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
                ((hxc) obj).a(charSequence.toString());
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
