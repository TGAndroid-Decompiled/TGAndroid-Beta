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
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class si6 implements TextWatcher {
    public final byte a;
    public final Object b;

    public si6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        byte b;
        py2 py2Var;
        boolean z2;
        nj j;
        ?? r7;
        String str2;
        py2 py2Var2;
        py2 py2Var3;
        boolean z3;
        boolean z4;
        int i;
        float f;
        float f2;
        String str3;
        boolean z5;
        gfc gfcVar;
        ?? r3;
        nj j2;
        String obj;
        int indexOf;
        gfc gfcVar2;
        int b2;
        ry9 ry9Var;
        String str4;
        boolean z6;
        boolean z7;
        boolean z8;
        long j3 = 0;
        String str5 = "";
        String str6 = null;
        r15 = null;
        r15 = null;
        r15 = null;
        String str7 = null;
        nj njVar = null;
        int i2 = 1;
        boolean z9 = false;
        switch (this.a) {
            case 0:
                ui6 ui6Var = (ui6) this.b;
                HashMap hashMap = ui6Var.I;
                ArrayList arrayList = ui6Var.H;
                ri6 ri6Var = ui6Var.a;
                ?? r6 = ui6Var.b;
                if (!ui6Var.L) {
                    ui6Var.L = true;
                    String h = d98.h(ri6Var.getText().toString(), false);
                    ri6Var.setText(h);
                    if (h.length() == 0) {
                        ui6.n(ui6Var, null);
                        r6.setHintText(null);
                        ui6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        int i3 = 4;
                        if (h.length() > 4) {
                            while (true) {
                                if (i3 >= i2) {
                                    String substring = h.substring(0, i3);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > i2) {
                                            String string = ce7.e1().getString("phone_code_last_matched_".concat(substring), str6);
                                            py2 py2Var4 = (py2) dp1.m(i2, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i4 = 0;
                                                while (true) {
                                                    if (i4 < size) {
                                                        Object obj2 = arrayList.get(i4);
                                                        i4++;
                                                        py2 py2Var5 = (py2) obj2;
                                                        if (Objects.equals(py2Var5.d, string)) {
                                                            py2Var4 = py2Var5;
                                                        }
                                                    }
                                                }
                                            }
                                            str6 = py2Var4;
                                        } else {
                                            str6 = (py2) list.get(0);
                                        }
                                    }
                                    if (str6 != null) {
                                        ri6Var.setText(substring);
                                        str = h.substring(i3) + r6.getText().toString();
                                        h = substring;
                                        z = true;
                                    } else {
                                        i3--;
                                        i2 = 1;
                                        str6 = null;
                                    }
                                } else {
                                    z = false;
                                    str = null;
                                }
                            }
                            if (!z) {
                                str = h.substring(1) + r6.getText().toString();
                                h = h.substring(0, 1);
                                ri6Var.setText(h);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        int size2 = arrayList.size();
                        int i5 = 0;
                        int i6 = 0;
                        py2 py2Var6 = null;
                        while (i6 < size2) {
                            Object obj3 = arrayList.get(i6);
                            i6++;
                            py2 py2Var7 = (py2) obj3;
                            if (py2Var7.c.startsWith(h)) {
                                int i7 = i5 + 1;
                                if (py2Var7.c.equals(h)) {
                                    if (py2Var6 == null || !py2Var6.c.equals(py2Var7.c)) {
                                        i5 = i7;
                                    }
                                    py2Var6 = py2Var7;
                                } else {
                                    i5 = i7;
                                }
                            }
                        }
                        if (i5 == 1 && py2Var6 != null && str == null) {
                            str = h.substring(py2Var6.c.length()) + r6.getText().toString();
                            h = py2Var6.c;
                            ri6Var.setText(h);
                        }
                        List list2 = (List) hashMap.get(h);
                        if (list2 == null) {
                            b = 0;
                            py2Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = ce7.e1().getString("phone_code_last_matched_" + h, null);
                            py2 py2Var8 = (py2) dp1.m(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i8 = 0;
                                while (i8 < size3) {
                                    Object obj4 = arrayList.get(i8);
                                    i8++;
                                    py2Var = (py2) obj4;
                                    if (Objects.equals(py2Var.d, string2)) {
                                        b = 0;
                                    }
                                }
                            }
                            py2Var = py2Var8;
                            b = 0;
                        } else {
                            b = 0;
                            py2Var = (py2) list2.get(0);
                        }
                        if (py2Var != null) {
                            ui6Var.K = true;
                            ui6Var.G = py2Var;
                            ui6Var.u(h, py2Var);
                            ui6Var.F = b;
                        } else {
                            ui6.n(ui6Var, null);
                            r6.setHintText(null);
                            ui6Var.F = (byte) 2;
                        }
                        if (!z) {
                            ri6Var.setSelection(ri6Var.getText().length());
                        }
                        if (str != null) {
                            r6.requestFocus();
                            r6.setText(str);
                            r6.setSelection(r6.length());
                        }
                        z2 = false;
                    }
                    ui6Var.L = z2;
                    return;
                }
                return;
            case 1:
                oj ojVar = oj.a;
                h87 h87Var = (h87) this.b;
                EditTextBoldCursor editTextBoldCursor = h87Var.p1;
                if (editable != null && !editable.toString().isEmpty()) {
                    j = nj.i(editable.toString(), ojVar);
                } else {
                    j = nj.j(0L, ojVar);
                }
                h87Var.H0(j, false, false, true);
                h87Var.o1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 2:
                cn7 cn7Var = (cn7) this.b;
                HashMap hashMap2 = cn7Var.v1;
                ArrayList arrayList2 = cn7Var.u1;
                if (!cn7Var.x1) {
                    cn7Var.x1 = true;
                    String h2 = d98.h(cn7Var.H1.getText().toString(), false);
                    cn7Var.H1.setText(h2);
                    if (h2.length() == 0) {
                        cn7Var.G0(null);
                        cn7Var.J1.setHintText((String) null);
                    } else {
                        if (h2.length() > 4) {
                            int i9 = 4;
                            while (true) {
                                if (i9 >= 1) {
                                    String substring2 = h2.substring(0, i9);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        py2Var3 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = ce7.e1().getString("phone_code_last_matched_".concat(substring2), null);
                                        py2Var3 = (py2) dp1.m(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i10 = 0;
                                            while (true) {
                                                if (i10 < size4) {
                                                    Object obj5 = arrayList2.get(i10);
                                                    i10++;
                                                    py2 py2Var9 = (py2) obj5;
                                                    if (Objects.equals(py2Var9.d, string3)) {
                                                        py2Var3 = py2Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        py2Var3 = (py2) list3.get(0);
                                    }
                                    if (py2Var3 != null) {
                                        cn7Var.H1.setText(substring2);
                                        str2 = h2.substring(i9) + cn7Var.J1.getText().toString();
                                        h2 = substring2;
                                        r7 = true;
                                    } else {
                                        i9--;
                                    }
                                } else {
                                    r7 = false;
                                    str2 = null;
                                }
                            }
                            if (r7 == false) {
                                str2 = h2.substring(1) + cn7Var.J1.getText().toString();
                                bn7 bn7Var = cn7Var.H1;
                                h2 = h2.substring(0, 1);
                                bn7Var.setText(h2);
                            }
                        } else {
                            r7 = false;
                            str2 = null;
                        }
                        int size5 = arrayList2.size();
                        int i11 = 0;
                        int i12 = 0;
                        py2 py2Var10 = null;
                        while (i12 < size5) {
                            Object obj6 = arrayList2.get(i12);
                            i12++;
                            py2 py2Var11 = (py2) obj6;
                            if (py2Var11.c.startsWith(h2)) {
                                i11++;
                                if (py2Var11.c.equals(h2)) {
                                    py2Var10 = py2Var11;
                                }
                            }
                        }
                        if (i11 == 1 && py2Var10 != null && str2 == null) {
                            str2 = h2.substring(py2Var10.c.length()) + cn7Var.J1.getText().toString();
                            bn7 bn7Var2 = cn7Var.H1;
                            String str8 = py2Var10.c;
                            bn7Var2.setText(str8);
                            h2 = str8;
                        }
                        List list4 = (List) hashMap2.get(h2);
                        if (list4 == null) {
                            py2Var2 = null;
                        } else if (list4.size() > 1) {
                            String string4 = ce7.e1().getString("phone_code_last_matched_" + h2, null);
                            py2Var2 = (py2) dp1.m(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i13 = 0;
                                while (true) {
                                    if (i13 < size6) {
                                        Object obj7 = arrayList2.get(i13);
                                        i13++;
                                        py2 py2Var12 = (py2) obj7;
                                        if (Objects.equals(py2Var12.d, string4)) {
                                            py2Var2 = py2Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            py2Var2 = (py2) list4.get(0);
                        }
                        if (py2Var2 != null) {
                            cn7Var.z1 = true;
                            cn7Var.H0(h2, py2Var2);
                        } else {
                            cn7Var.G0(null);
                            cn7Var.J1.setHintText((String) null);
                        }
                        if (r7 == false) {
                            bn7 bn7Var3 = cn7Var.H1;
                            bn7Var3.setSelection(bn7Var3.getText().length());
                        }
                        if (str2 != null && str2.length() != 0) {
                            cn7Var.J1.requestFocus();
                            cn7Var.J1.setText(str2);
                            bn7 bn7Var4 = cn7Var.J1;
                            bn7Var4.setSelection(bn7Var4.length());
                        }
                    }
                    cn7Var.x1 = false;
                    cn7Var.M0();
                    return;
                }
                return;
            case 3:
                zn7 zn7Var = (zn7) this.b;
                if (zn7Var.M) {
                    zn7Var.K0(editable.toString().trim());
                    return;
                }
                return;
            case 4:
                lv7 lv7Var = (lv7) this.b;
                if (editable != null) {
                    str5 = editable.toString();
                }
                int indexOf2 = str5.indexOf(46);
                if (!lv7Var.w1 && indexOf2 >= 0 && (str5.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str5.length());
                    return;
                }
                if (str5.isEmpty() || ".".equals(str5)) {
                    z9 = true;
                }
                if (!z9) {
                    njVar = nj.i(str5, oj.b);
                }
                if (!z9) {
                    if (njVar == null) {
                        editable.delete(str5.length() - 1, str5.length());
                        return;
                    }
                    j3 = njVar.b;
                }
                lv7Var.E0(j3);
                return;
            case 5:
                e18 e18Var = (e18) this.b;
                if (e18Var.r.length() == 4 && kha.q == 0) {
                    e18Var.n(false);
                    return;
                }
                return;
            case 6:
                hb8 hb8Var = ((jb8) this.b).t0;
                if (hb8Var != null) {
                    hb8Var.l(editable);
                    return;
                }
                return;
            case 7:
                zi8 zi8Var = (zi8) this.b;
                int length = zi8Var.a.getText().length();
                fm0 fm0Var = zi8Var.I;
                int i14 = zi8Var.y;
                if (length > (i14 * 7) / 10) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                fm0Var.a(z3, true);
                fm0 fm0Var2 = zi8Var.J;
                if (length > i14) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                fm0Var2.a(z4, true);
                zi8Var.f.l(Integer.toString(i14 - length), false);
                return;
            case 8:
                my9 my9Var = (my9) this.b;
                ImageView imageView = my9Var.b;
                xs0 xs0Var = my9Var.d;
                if (xs0Var.length() > 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                if (imageView.getAlpha() == 0.0f) {
                    i2 = 0;
                }
                if (i != i2) {
                    ViewPropertyAnimator animate = imageView.animate();
                    float f3 = 1.0f;
                    if (i != 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ViewPropertyAnimator duration = animate.alpha(f).setDuration(150L);
                    if (i != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.1f;
                    }
                    ViewPropertyAnimator scaleX = duration.scaleX(f2);
                    if (i == 0) {
                        f3 = 0.1f;
                    }
                    scaleX.scaleY(f3).start();
                }
                my9Var.a(xs0Var.getText().toString());
                return;
            case 9:
                return;
            case 10:
                p2a p2aVar = (p2a) this.b;
                py pyVar = p2aVar.h;
                if (pyVar.getText() != null && gl.K3(pyVar.getText(), null).length() != 0) {
                    str3 = pyVar.getText().toString();
                } else {
                    str3 = null;
                }
                p2aVar.G.v(str3, true, true);
                m3a m3aVar = p2aVar.n;
                if (m3aVar != null) {
                    m3aVar.L1(null);
                    p2aVar.n.M1(TextUtils.isEmpty(str3), true);
                }
                if (pyVar != null) {
                    pyVar.clearAnimation();
                    pyVar.animate().translationX(0.0f).setInterpolator(t43.h).start();
                }
                p2aVar.b(false);
                return;
            case 11:
                ((c4a) this.b).l2 = editable.toString();
                c4a c4aVar = (c4a) this.b;
                if (!c4aVar.U1) {
                    String str9 = c4aVar.q2;
                    String str10 = c4aVar.l2;
                    if (str10 == null) {
                        str10 = "";
                    }
                    if (!TextUtils.equals(str9, str10)) {
                        ((c4a) this.b).b1();
                        c4a c4aVar2 = (c4a) this.b;
                        String str11 = c4aVar2.l2;
                        if (str11 != null && str11.length() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        c4aVar2.p2 = z5;
                    }
                    c4a c4aVar3 = (c4a) this.b;
                    String str12 = c4aVar3.B2;
                    String str13 = c4aVar3.l2;
                    if (str13 != null) {
                        str5 = str13;
                    }
                    if (!TextUtils.equals(str12, str5)) {
                        ((c4a) this.b).a1();
                        c4a c4aVar4 = (c4a) this.b;
                        String str14 = c4aVar4.l2;
                        if (str14 != null && str14.length() > 3 && !TextUtils.isEmpty(ce7.s1(((c4a) this.b).a).l4.Q.f)) {
                            z9 = true;
                        }
                        c4aVar4.w2 = z9;
                    }
                    a4a a4aVar = ((c4a) this.b).s2;
                    gl.r(a4aVar);
                    gl.e3(a4aVar, 400L);
                    a4a a4aVar2 = ((c4a) this.b).D2;
                    gl.r(a4aVar2);
                    gl.e3(a4aVar2, 400L);
                }
                ((c4a) this.b).j2.O(true);
                return;
            case 12:
                m5a m5aVar = (m5a) this.b;
                if (!m5aVar.h && (gfcVar = m5aVar.n) != null && editable != null) {
                    gfcVar.a(editable.toString());
                    return;
                }
                return;
            case 13:
                s6a s6aVar = (s6a) this.b;
                EditTextBoldCursor editTextBoldCursor2 = s6aVar.m1;
                if (editable != null && !editable.toString().isEmpty() && !".".equals(editable.toString())) {
                    r3 = false;
                } else {
                    r3 = true;
                }
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                if (r3 == false) {
                    j2 = nj.i(editable.toString(), s6aVar.y1.a);
                } else {
                    j2 = nj.j(0L, s6aVar.y1.a);
                }
                s6aVar.F0(j2, false, false, true);
                s6aVar.l1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                return;
            case 14:
                return;
            case 15:
                lcb lcbVar = (lcb) this.b;
                if (!lcbVar.n && (gfcVar2 = lcbVar.r) != null && editable != null) {
                    gfcVar2.a(editable.toString());
                    return;
                }
                return;
            case 16:
                qhb qhbVar = (qhb) this.b;
                ohb ohbVar = qhbVar.c;
                if (ohbVar != null && ohbVar.getVisibility() == 0) {
                    qhbVar.e();
                    return;
                }
                return;
            case 17:
                hmb hmbVar = (hmb) this.b;
                if (!hmbVar.y) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    hn hnVar = hmbVar.n;
                    if (length2 > 16) {
                        hnVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        hnVar.setText("");
                    }
                    gfc gfcVar3 = hmbVar.x;
                    if (gfcVar3 != null) {
                        gfcVar3.a(trim);
                    }
                    y57 y57Var = hmbVar.r;
                    if (y57Var != null) {
                        y57Var.M1 = true;
                        hmbVar.d.z3(y57Var, null, false, false, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                ntb ntbVar = (ntb) this.b;
                if (!ntbVar.I) {
                    if (ntbVar.a.length() > 0) {
                        String str15 = "https://" + ntbVar.getMessagesController().N2 + "/addtheme/" + ((Object) ntbVar.a.getText());
                        String a0 = sc6.a0("ThemeHelpLink", null, 2131743826, str15);
                        int indexOf3 = a0.indexOf(str15);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str15, ntbVar), indexOf3, str15.length() + indexOf3, 33);
                        }
                        ntbVar.d.setText(TextUtils.concat(ntbVar.H, "\n\n", spannableStringBuilder));
                        return;
                    }
                    ntbVar.d.setText(ntbVar.H);
                    return;
                }
                return;
            case 19:
                String trim2 = editable.toString().trim();
                n0c n0cVar = (n0c) this.b;
                String str16 = n0cVar.n;
                if (trim2.length() > 0) {
                    str5 = trim2.substring(0, 1).toUpperCase();
                    n0cVar.n = str5;
                } else {
                    n0cVar.n = "";
                }
                if (!str16.equals(str5)) {
                    u36 u36Var = new u36(1, null);
                    u36Var.a(n0cVar.n);
                    gd9 gd9Var = n0cVar.w;
                    if (gd9Var != null) {
                        gd9Var.b(u36Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                e3c e3cVar = (e3c) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                e3cVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    e3cVar.M = e3cVar.M.substring(1);
                }
                e3cVar.l(true);
                e3cVar.n();
                return;
            case 21:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                k9c k9cVar = twoStepVerificationActivity.W;
                if (twoStepVerificationActivity.V) {
                    gl.r(k9cVar);
                    k9cVar.run();
                    return;
                }
                return;
            case 22:
                nec necVar = (nec) this.b;
                String obj8 = necVar.L.getText().toString();
                oec oecVar = necVar.M;
                if (oecVar.n1.getAdapter() == null) {
                    b2 = 0;
                } else {
                    b2 = oecVar.n1.getAdapter().b();
                }
                oecVar.H0(obj8);
                if (TextUtils.isEmpty(obj8) && (ry9Var = oecVar.n1) != null) {
                    r99 adapter = ry9Var.getAdapter();
                    k99 k99Var = oecVar.p1;
                    if (adapter != k99Var) {
                        ry9 ry9Var2 = oecVar.n1;
                        ry9Var2.X1 = false;
                        ry9Var2.Y1 = false;
                        ry9Var2.setAdapter(k99Var);
                        ry9 ry9Var3 = oecVar.n1;
                        ry9Var3.X1 = true;
                        ry9Var3.Y1 = false;
                        if (b2 == 0) {
                            oecVar.K0(0);
                        }
                    }
                }
                oecVar.u1.setVisibility(0);
                return;
            case 23:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() != 0) {
                    sec secVar = usersSelectActivity.h;
                    boolean z10 = secVar.n;
                    if (!z10) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z10) {
                            secVar.n = true;
                            secVar.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(sc6.M0(2131747890, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    return;
                }
                usersSelectActivity.O = false;
                usersSelectActivity.N = false;
                sec secVar2 = usersSelectActivity.h;
                if (secVar2.n) {
                    secVar2.n = false;
                    secVar2.f();
                }
                usersSelectActivity.h.L(null);
                usersSelectActivity.d.setFastScrollVisible(true);
                usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                usersSelectActivity.f.d.setText(sc6.M0(2131747946, null));
                return;
            case 24:
                mqc mqcVar = (mqc) this.b;
                mqcVar.n = editable.toString();
                eqc eqcVar = mqcVar.L;
                if (eqcVar != null) {
                    eqcVar.invalidate();
                    return;
                }
                return;
            case 25:
                return;
            case 26:
                ((zwc) this.b).B0();
                return;
            case 27:
                final hxc hxcVar = (hxc) this.b;
                ArrayList arrayList3 = hxcVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = hxcVar.L;
                if (runnable != null) {
                    gl.r(runnable);
                    hxcVar.L = null;
                }
                if (hxcVar.F != 0) {
                    hxcVar.getConnectionsManager().cancelRequest(hxcVar.F, true);
                    hxcVar.F = 0;
                }
                if (WalletEngine2.isValidRecipientAddress(trim3)) {
                    str4 = trim3;
                } else {
                    str4 = null;
                }
                hxcVar.y = str4;
                if (str4 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str7 = lowerCase2;
                    }
                }
                hxcVar.E = str7;
                final int i15 = hxcVar.K + 1;
                hxcVar.K = i15;
                if (!TextUtils.isEmpty(trim3) && hxcVar.y == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                hxcVar.M = z6;
                hxcVar.x.g(null, true, false, false, false, 0L, false, 0, i15);
                d51 d51Var = hxcVar.a0;
                if (d51Var != null) {
                    if (hxcVar.y != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    d51Var.setEnabled(z7);
                }
                if (!TextUtils.isEmpty(trim3) && hxcVar.y == null && hxcVar.E == null) {
                    hxcVar.h0(trim3);
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r4;
                            hxc hxcVar2 = hxcVar;
                            switch (b3) {
                                case 0:
                                    hxcVar2.e0(i15, trim3);
                                    return;
                                default:
                                    hxcVar2.L = null;
                                    cy9 cy9Var = hxcVar2.x;
                                    int i16 = i15;
                                    cy9Var.h(trim3, true, false, false, false, false, 0L, false, 0, i16, 0L, new puc(hxcVar2, i16, (byte) 2));
                                    return;
                            }
                        }
                    };
                    hxcVar.L = runnable2;
                    gl.e3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    hxcVar.a.g3.O(true);
                    final String str17 = hxcVar.E;
                    if (str17 != null) {
                        Runnable runnable3 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                hxc hxcVar2 = hxcVar;
                                switch (b3) {
                                    case 0:
                                        hxcVar2.e0(i15, str17);
                                        return;
                                    default:
                                        hxcVar2.L = null;
                                        cy9 cy9Var = hxcVar2.x;
                                        int i16 = i15;
                                        cy9Var.h(str17, true, false, false, false, false, 0L, false, 0, i16, 0L, new puc(hxcVar2, i16, (byte) 2));
                                        return;
                                }
                            }
                        };
                        hxcVar.L = runnable3;
                        gl.e3(runnable3, 300L);
                    }
                }
                hxcVar.n0(true);
                return;
            case 28:
                uxc uxcVar = (uxc) this.b;
                if (uxcVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && uxcVar.b()) {
                    uxcVar.setError(false);
                }
                uxcVar.e();
                uxcVar.d();
                if (uxcVar.a.hasFocus()) {
                    uxcVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = uxcVar.f;
                if (runnable4 != null) {
                    runnable4.run();
                    return;
                }
                return;
            default:
                wt wtVar = (wt) this.b;
                ImageView imageView2 = wtVar.K;
                if (editable.length() > 0 && wtVar.U) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                gl.Q3(imageView2, z8, true);
                String obj9 = editable.toString();
                o oVar = wtVar.C0;
                String lowerCase3 = obj9.toLowerCase();
                ig7 ig7Var = oVar.X0;
                if (ig7Var != null) {
                    gl.r(ig7Var);
                    oVar.X0 = null;
                }
                if (TextUtils.isEmpty(lowerCase3)) {
                    oVar.F.clear();
                    oVar.G = lowerCase3;
                    oVar.v0[0].c.E.clear();
                    oVar.b0(false);
                    boolean e = oVar.v0[0].e();
                    m[] mVarArr = oVar.v0;
                    if (e) {
                        if (mVarArr[0].getWebView() != null) {
                            nv0 webView = oVar.v0[0].getWebView();
                            webView.J = new xs(oVar, (byte) 7);
                            webView.findAllAsync("");
                            oVar.f0();
                        }
                    } else {
                        mVarArr[0].b.k1();
                        oVar.U(0);
                    }
                    oVar.Y0 = -1;
                    return;
                }
                int i16 = oVar.Y0 + 1;
                oVar.Y0 = i16;
                if (oVar.v0[0].e()) {
                    oVar.b0(true);
                    if (oVar.v0[0].getWebView() != null) {
                        nv0 webView2 = oVar.v0[0].getWebView();
                        webView2.J = new xs(oVar, (byte) 7);
                        webView2.findAllAsync(lowerCase3);
                        oVar.f0();
                        return;
                    }
                    return;
                }
                ig7 ig7Var2 = new ig7(oVar, lowerCase3, i16, (byte) 3);
                oVar.X0 = ig7Var2;
                gl.e3(ig7Var2, 400L);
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
                e18 e18Var = (e18) this.b;
                LinkedList linkedList = e18Var.W;
                LinkedList linkedList2 = e18Var.V;
                Drawable drawable = e18Var.a;
                if (drawable instanceof pi7) {
                    pi7 pi7Var = (pi7) drawable;
                    pi7Var.C = null;
                    pi7Var.x();
                    float f = pi7Var.h;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        pi7Var.v(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        pi7Var.w();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            e18Var.a(pi7Var);
                            return;
                        }
                        linkedList2.offer(new zs6(this, z, pi7Var, (byte) 7));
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
                vna vnaVar = (vna) obj;
                vnaVar.m();
                n7 j = vna.j(vnaVar);
                if (j != null) {
                    j.l(vnaVar.s);
                    return;
                }
                return;
            case 15:
            case 16:
            case 17:
                return;
            case 18:
                ntb ntbVar = (ntb) obj;
                if (!ntbVar.G) {
                    ntbVar.X(ntbVar.a.getText().toString(), false);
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
                ((zrc) obj).a(charSequence.toString());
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
