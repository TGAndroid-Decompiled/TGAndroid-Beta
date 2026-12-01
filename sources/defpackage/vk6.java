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
public final class vk6 implements TextWatcher {
    public final byte a;
    public final Object b;

    public vk6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        byte b;
        kz2 kz2Var;
        boolean z2;
        kz2 kz2Var2;
        nj j;
        String str2;
        ?? r6;
        kz2 kz2Var3;
        kz2 kz2Var4;
        boolean z3;
        boolean z4;
        int i;
        float f;
        String str3;
        boolean z5;
        shc shcVar;
        ?? r3;
        nj j2;
        String obj;
        int indexOf;
        shc shcVar2;
        int b2;
        b1a b1aVar;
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
        nj njVar = null;
        int i3 = 1;
        boolean z8 = false;
        switch (this.a) {
            case 0:
                xk6 xk6Var = (xk6) this.b;
                HashMap hashMap = xk6Var.I;
                ArrayList arrayList = xk6Var.H;
                uk6 uk6Var = xk6Var.a;
                ?? r5 = xk6Var.b;
                if (!xk6Var.L) {
                    xk6Var.L = true;
                    String h = ob8.h(uk6Var.getText().toString(), false);
                    uk6Var.setText(h);
                    if (h.length() == 0) {
                        xk6.n(xk6Var, null);
                        r5.setHintText(null);
                        xk6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        if (h.length() > 4) {
                            while (true) {
                                if (i2 >= i3) {
                                    String substring = h.substring(0, i2);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > i3) {
                                            String string = fg7.e1().getString("phone_code_last_matched_".concat(substring), r13);
                                            kz2Var2 = (kz2) pp1.m(i3, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i4 = 0;
                                                while (i4 < size) {
                                                    Object obj2 = arrayList.get(i4);
                                                    i4++;
                                                    r13 = (kz2) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                        kz2Var2 = r13;
                                                    }
                                                }
                                            }
                                        } else {
                                            kz2Var2 = (kz2) list.get(0);
                                        }
                                    } else {
                                        kz2Var2 = r13;
                                    }
                                    if (kz2Var2 != null) {
                                        uk6Var.setText(substring);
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
                                uk6Var.setText(h);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        int size2 = arrayList.size();
                        int i5 = 0;
                        int i6 = 0;
                        kz2 kz2Var5 = null;
                        while (i6 < size2) {
                            Object obj3 = arrayList.get(i6);
                            i6++;
                            kz2 kz2Var6 = (kz2) obj3;
                            if (kz2Var6.c.startsWith(h)) {
                                int i7 = i5 + 1;
                                if (kz2Var6.c.equals(h)) {
                                    if (kz2Var5 == null || !kz2Var5.c.equals(kz2Var6.c)) {
                                        i5 = i7;
                                    }
                                    kz2Var5 = kz2Var6;
                                } else {
                                    i5 = i7;
                                }
                            }
                        }
                        if (i5 == 1 && kz2Var5 != null && str == null) {
                            str = h.substring(kz2Var5.c.length()) + r5.getText().toString();
                            h = kz2Var5.c;
                            uk6Var.setText(h);
                        }
                        List list2 = (List) hashMap.get(h);
                        if (list2 == null) {
                            b = 0;
                            kz2Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = fg7.e1().getString("phone_code_last_matched_" + h, null);
                            kz2 kz2Var7 = (kz2) pp1.m(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i8 = 0;
                                while (i8 < size3) {
                                    Object obj4 = arrayList.get(i8);
                                    i8++;
                                    kz2 kz2Var8 = (kz2) obj4;
                                    if (Objects.equals(kz2Var8.d, string2)) {
                                        kz2Var = kz2Var8;
                                        b = 0;
                                    }
                                }
                            }
                            kz2Var = kz2Var7;
                            b = 0;
                        } else {
                            b = 0;
                            kz2Var = (kz2) list2.get(0);
                        }
                        if (kz2Var != null) {
                            xk6Var.K = true;
                            xk6Var.G = kz2Var;
                            xk6Var.u(h, kz2Var);
                            xk6Var.F = b;
                        } else {
                            xk6.n(xk6Var, null);
                            r5.setHintText(null);
                            xk6Var.F = (byte) 2;
                        }
                        if (!z) {
                            uk6Var.setSelection(uk6Var.getText().length());
                        }
                        if (str != null) {
                            r5.requestFocus();
                            r5.setText(str);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    xk6Var.L = z2;
                    return;
                }
                return;
            case 1:
                oj ojVar = oj.a;
                ka7 ka7Var = (ka7) this.b;
                EditTextBoldCursor editTextBoldCursor = ka7Var.l1;
                if (editable != null && !editable.toString().isEmpty()) {
                    j = nj.i(editable.toString(), ojVar);
                } else {
                    j = nj.j(0L, ojVar);
                }
                ka7Var.B0(j, false, false, true);
                ka7Var.k1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 2:
                ep7 ep7Var = (ep7) this.b;
                HashMap hashMap2 = ep7Var.r1;
                ArrayList arrayList2 = ep7Var.q1;
                if (!ep7Var.t1) {
                    ep7Var.t1 = true;
                    String h2 = ob8.h(ep7Var.D1.getText().toString(), false);
                    ep7Var.D1.setText(h2);
                    if (h2.length() == 0) {
                        ep7Var.A0(null);
                        ep7Var.F1.setHintText((String) null);
                    } else {
                        if (h2.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring2 = h2.substring(0, i2);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        kz2Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = fg7.e1().getString("phone_code_last_matched_".concat(substring2), null);
                                        kz2Var4 = (kz2) pp1.m(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i9 = 0;
                                            while (true) {
                                                if (i9 < size4) {
                                                    Object obj5 = arrayList2.get(i9);
                                                    i9++;
                                                    kz2 kz2Var9 = (kz2) obj5;
                                                    if (Objects.equals(kz2Var9.d, string3)) {
                                                        kz2Var4 = kz2Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        kz2Var4 = (kz2) list3.get(0);
                                    }
                                    if (kz2Var4 != null) {
                                        ep7Var.D1.setText(substring2);
                                        str2 = h2.substring(i2) + ep7Var.F1.getText().toString();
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
                                str2 = h2.substring(1) + ep7Var.F1.getText().toString();
                                dp7 dp7Var = ep7Var.D1;
                                h2 = h2.substring(0, 1);
                                dp7Var.setText(h2);
                            }
                        } else {
                            str2 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        kz2 kz2Var10 = null;
                        int i10 = 0;
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj6 = arrayList2.get(i11);
                            i11++;
                            kz2 kz2Var11 = (kz2) obj6;
                            if (kz2Var11.c.startsWith(h2)) {
                                i10++;
                                if (kz2Var11.c.equals(h2)) {
                                    kz2Var10 = kz2Var11;
                                }
                            }
                        }
                        if (i10 == 1 && kz2Var10 != null && str2 == null) {
                            str2 = h2.substring(kz2Var10.c.length()) + ep7Var.F1.getText().toString();
                            dp7 dp7Var2 = ep7Var.D1;
                            String str7 = kz2Var10.c;
                            dp7Var2.setText(str7);
                            h2 = str7;
                        }
                        List list4 = (List) hashMap2.get(h2);
                        if (list4 == null) {
                            kz2Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = fg7.e1().getString("phone_code_last_matched_" + h2, null);
                            kz2Var3 = (kz2) pp1.m(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i12 = 0;
                                while (true) {
                                    if (i12 < size6) {
                                        Object obj7 = arrayList2.get(i12);
                                        i12++;
                                        kz2 kz2Var12 = (kz2) obj7;
                                        if (Objects.equals(kz2Var12.d, string4)) {
                                            kz2Var3 = kz2Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            kz2Var3 = (kz2) list4.get(0);
                        }
                        if (kz2Var3 != null) {
                            ep7Var.v1 = true;
                            ep7Var.B0(h2, kz2Var3);
                        } else {
                            ep7Var.A0(null);
                            ep7Var.F1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            dp7 dp7Var3 = ep7Var.D1;
                            dp7Var3.setSelection(dp7Var3.getText().length());
                        }
                        if (str2 != null && str2.length() != 0) {
                            ep7Var.F1.requestFocus();
                            ep7Var.F1.setText(str2);
                            dp7 dp7Var4 = ep7Var.F1;
                            dp7Var4.setSelection(dp7Var4.length());
                        }
                    }
                    ep7Var.t1 = false;
                    ep7Var.G0();
                    return;
                }
                return;
            case 3:
                gq7 gq7Var = (gq7) this.b;
                if (gq7Var.M) {
                    gq7Var.W0(editable.toString().trim());
                    return;
                }
                return;
            case 4:
                wx7 wx7Var = (wx7) this.b;
                if (editable != null) {
                    str5 = editable.toString();
                }
                int indexOf2 = str5.indexOf(46);
                if (!wx7Var.s1 && indexOf2 >= 0 && (str5.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str5.length());
                    return;
                }
                if (str5.isEmpty() || ".".equals(str5)) {
                    z8 = true;
                }
                if (!z8) {
                    njVar = nj.i(str5, oj.b);
                }
                if (!z8) {
                    if (njVar == null) {
                        editable.delete(str5.length() - 1, str5.length());
                        return;
                    }
                    j3 = njVar.b;
                }
                wx7Var.y0(j3);
                return;
            case 5:
                o38 o38Var = (o38) this.b;
                if (o38Var.r.length() == 4 && vja.q == 0) {
                    o38Var.n(false);
                    return;
                }
                return;
            case 6:
                rd8 rd8Var = ((td8) this.b).t0;
                if (rd8Var != null) {
                    rd8Var.h(editable);
                    return;
                }
                return;
            case 7:
                ml8 ml8Var = (ml8) this.b;
                int length = ml8Var.a.getText().length();
                qm0 qm0Var = ml8Var.I;
                int i13 = ml8Var.y;
                if (length > (i13 * 7) / 10) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                qm0Var.a(z3, true);
                qm0 qm0Var2 = ml8Var.J;
                if (length > i13) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                qm0Var2.a(z4, true);
                ml8Var.f.l(Integer.toString(i13 - length), false);
                return;
            case 8:
                v0a v0aVar = (v0a) this.b;
                ImageView imageView = v0aVar.b;
                jt0 jt0Var = v0aVar.d;
                if (jt0Var.length() > 0) {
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
                v0aVar.a(jt0Var.getText().toString());
                return;
            case 9:
                return;
            case 10:
                y4a y4aVar = (y4a) this.b;
                bz bzVar = y4aVar.h;
                if (bzVar.getText() != null && gl.K3(bzVar.getText(), null).length() != 0) {
                    str3 = bzVar.getText().toString();
                } else {
                    str3 = null;
                }
                y4aVar.G.v(str3, true, true);
                v5a v5aVar = y4aVar.n;
                if (v5aVar != null) {
                    v5aVar.O1(null);
                    y4aVar.n.P1(TextUtils.isEmpty(str3), true);
                }
                if (bzVar != null) {
                    bzVar.clearAnimation();
                    bzVar.animate().translationX(0.0f).setInterpolator(q53.h).start();
                }
                y4aVar.b(false);
                return;
            case 11:
                ((l6a) this.b).h2 = editable.toString();
                l6a l6aVar = (l6a) this.b;
                if (!l6aVar.Q1) {
                    String str8 = l6aVar.m2;
                    String str9 = l6aVar.h2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((l6a) this.b).V0();
                        l6a l6aVar2 = (l6a) this.b;
                        String str10 = l6aVar2.h2;
                        if (str10 != null && str10.length() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        l6aVar2.l2 = z5;
                    }
                    l6a l6aVar3 = (l6a) this.b;
                    String str11 = l6aVar3.x2;
                    String str12 = l6aVar3.h2;
                    if (str12 != null) {
                        str5 = str12;
                    }
                    if (!TextUtils.equals(str11, str5)) {
                        ((l6a) this.b).U0();
                        l6a l6aVar4 = (l6a) this.b;
                        String str13 = l6aVar4.h2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(fg7.s1(((l6a) this.b).a).l4.Q.f)) {
                            z8 = true;
                        }
                        l6aVar4.s2 = z8;
                    }
                    j6a j6aVar = ((l6a) this.b).o2;
                    gl.r(j6aVar);
                    gl.e3(j6aVar, 400L);
                    j6a j6aVar2 = ((l6a) this.b).z2;
                    gl.r(j6aVar2);
                    gl.e3(j6aVar2, 400L);
                }
                ((l6a) this.b).f2.O(true);
                return;
            case 12:
                w7a w7aVar = (w7a) this.b;
                if (!w7aVar.h && (shcVar = w7aVar.n) != null && editable != null) {
                    shcVar.a(editable.toString());
                    return;
                }
                return;
            case 13:
                c9a c9aVar = (c9a) this.b;
                EditTextBoldCursor editTextBoldCursor2 = c9aVar.i1;
                if (editable != null && !editable.toString().isEmpty() && !".".equals(editable.toString())) {
                    r3 = false;
                } else {
                    r3 = true;
                }
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                if (r3 == false) {
                    j2 = nj.i(editable.toString(), c9aVar.u1.a);
                } else {
                    j2 = nj.j(0L, c9aVar.u1.a);
                }
                c9aVar.z0(j2, false, false, true);
                c9aVar.h1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                return;
            case 14:
                return;
            case 15:
                veb vebVar = (veb) this.b;
                if (!vebVar.n && (shcVar2 = vebVar.r) != null && editable != null) {
                    shcVar2.a(editable.toString());
                    return;
                }
                return;
            case 16:
                ckb ckbVar = (ckb) this.b;
                akb akbVar = ckbVar.c;
                if (akbVar != null && akbVar.getVisibility() == 0) {
                    ckbVar.e();
                    return;
                }
                return;
            case 17:
                vob vobVar = (vob) this.b;
                if (!vobVar.y) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    hn hnVar = vobVar.n;
                    if (length2 > 16) {
                        hnVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        hnVar.setText("");
                    }
                    shc shcVar3 = vobVar.x;
                    if (shcVar3 != null) {
                        shcVar3.a(trim);
                    }
                    a87 a87Var = vobVar.r;
                    if (a87Var != null) {
                        a87Var.M1 = true;
                        vobVar.d.z3(a87Var, null, false, false, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                awb awbVar = (awb) this.b;
                if (!awbVar.I) {
                    if (awbVar.a.length() > 0) {
                        String str14 = "https://" + awbVar.getMessagesController().N2 + "/addtheme/" + ((Object) awbVar.a.getText());
                        String a0 = ve6.a0("ThemeHelpLink", null, 2131743826, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, awbVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        awbVar.d.setText(TextUtils.concat(awbVar.H, "\n\n", spannableStringBuilder));
                        return;
                    }
                    awbVar.d.setText(awbVar.H);
                    return;
                }
                return;
            case 19:
                String trim2 = editable.toString().trim();
                b3c b3cVar = (b3c) this.b;
                String str15 = b3cVar.n;
                if (trim2.length() > 0) {
                    str5 = trim2.substring(0, 1).toUpperCase();
                    b3cVar.n = str5;
                } else {
                    b3cVar.n = "";
                }
                if (!str15.equals(str5)) {
                    v56 v56Var = new v56(1, null);
                    v56Var.a(b3cVar.n);
                    rf9 rf9Var = b3cVar.w;
                    if (rf9Var != null) {
                        rf9Var.b(v56Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                q5c q5cVar = (q5c) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                q5cVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    q5cVar.M = q5cVar.M.substring(1);
                }
                q5cVar.l(true);
                q5cVar.n();
                return;
            case 21:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                wbc wbcVar = twoStepVerificationActivity.W;
                if (twoStepVerificationActivity.V) {
                    gl.r(wbcVar);
                    wbcVar.run();
                    return;
                }
                return;
            case 22:
                zgc zgcVar = (zgc) this.b;
                String obj8 = zgcVar.L.getText().toString();
                ahc ahcVar = zgcVar.M;
                if (ahcVar.j1.getAdapter() == null) {
                    b2 = 0;
                } else {
                    b2 = ahcVar.j1.getAdapter().b();
                }
                ahcVar.B0(obj8);
                if (TextUtils.isEmpty(obj8) && (b1aVar = ahcVar.j1) != null) {
                    bc9 adapter = b1aVar.getAdapter();
                    sb9 sb9Var = ahcVar.l1;
                    if (adapter != sb9Var) {
                        b1a b1aVar2 = ahcVar.j1;
                        b1aVar2.X1 = false;
                        b1aVar2.Y1 = false;
                        b1aVar2.setAdapter(sb9Var);
                        b1a b1aVar3 = ahcVar.j1;
                        b1aVar3.X1 = true;
                        b1aVar3.Y1 = false;
                        if (b2 == 0) {
                            ahcVar.E0(0);
                        }
                    }
                }
                ahcVar.q1.setVisibility(0);
                return;
            case 23:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() != 0) {
                    ehc ehcVar = usersSelectActivity.h;
                    boolean z9 = ehcVar.n;
                    if (!z9) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z9) {
                            ehcVar.n = true;
                            ehcVar.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(ve6.M0(2131747890, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    return;
                }
                usersSelectActivity.O = false;
                usersSelectActivity.N = false;
                ehc ehcVar2 = usersSelectActivity.h;
                if (ehcVar2.n) {
                    ehcVar2.n = false;
                    ehcVar2.f();
                }
                usersSelectActivity.h.L(null);
                usersSelectActivity.d.setFastScrollVisible(true);
                usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                usersSelectActivity.f.d.setText(ve6.M0(2131747946, null));
                return;
            case 24:
                zsc zscVar = (zsc) this.b;
                zscVar.n = editable.toString();
                rsc rscVar = zscVar.L;
                if (rscVar != null) {
                    rscVar.invalidate();
                    return;
                }
                return;
            case 25:
                return;
            case 26:
                ((nzc) this.b).B0();
                return;
            case 27:
                final vzc vzcVar = (vzc) this.b;
                ArrayList arrayList3 = vzcVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = vzcVar.L;
                if (runnable != null) {
                    gl.r(runnable);
                    vzcVar.L = null;
                }
                if (vzcVar.F != 0) {
                    vzcVar.getConnectionsManager().cancelRequest(vzcVar.F, true);
                    vzcVar.F = 0;
                }
                if (WalletEngine2.isValidRecipientAddress(trim3)) {
                    str4 = trim3;
                } else {
                    str4 = null;
                }
                vzcVar.y = str4;
                if (str4 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str6 = lowerCase2;
                    }
                }
                vzcVar.E = str6;
                final int i14 = vzcVar.K + 1;
                vzcVar.K = i14;
                if (!TextUtils.isEmpty(trim3) && vzcVar.y == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                vzcVar.M = z6;
                vzcVar.x.g(null, true, false, false, false, 0L, false, 0, i14);
                o51 o51Var = vzcVar.a0;
                if (o51Var != null) {
                    if (vzcVar.y != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    o51Var.setEnabled(z7);
                }
                if (!TextUtils.isEmpty(trim3) && vzcVar.y == null && vzcVar.E == null) {
                    vzcVar.i0(trim3);
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r4;
                            vzc vzcVar2 = vzcVar;
                            switch (b3) {
                                case 0:
                                    vzcVar2.f0(i14, trim3);
                                    return;
                                default:
                                    vzcVar2.L = null;
                                    l0a l0aVar = vzcVar2.x;
                                    int i15 = i14;
                                    l0aVar.h(trim3, true, false, false, false, false, 0L, false, 0, i15, 0L, new kyc(vzcVar2, i15, (byte) 1));
                                    return;
                            }
                        }
                    };
                    vzcVar.L = runnable2;
                    gl.e3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    vzcVar.a.g3.O(true);
                    final String str16 = vzcVar.E;
                    if (str16 != null) {
                        Runnable runnable3 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                vzc vzcVar2 = vzcVar;
                                switch (b3) {
                                    case 0:
                                        vzcVar2.f0(i14, str16);
                                        return;
                                    default:
                                        vzcVar2.L = null;
                                        l0a l0aVar = vzcVar2.x;
                                        int i15 = i14;
                                        l0aVar.h(str16, true, false, false, false, false, 0L, false, 0, i15, 0L, new kyc(vzcVar2, i15, (byte) 1));
                                        return;
                                }
                            }
                        };
                        vzcVar.L = runnable3;
                        gl.e3(runnable3, 300L);
                    }
                }
                vzcVar.o0(true);
                return;
            case 28:
                d0d d0dVar = (d0d) this.b;
                if (d0dVar.K && !TextUtils.equals(editable, d0dVar.L)) {
                    d0dVar.K = false;
                }
                d0dVar.p0();
                return;
            default:
                p0d p0dVar = (p0d) this.b;
                if (p0dVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && p0dVar.b()) {
                    p0dVar.setError(false);
                }
                p0dVar.e();
                p0dVar.d();
                if (p0dVar.a.hasFocus()) {
                    p0dVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = p0dVar.f;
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
                o38 o38Var = (o38) this.b;
                LinkedList linkedList = o38Var.W;
                LinkedList linkedList2 = o38Var.V;
                Drawable drawable = o38Var.a;
                if (drawable instanceof tk7) {
                    tk7 tk7Var = (tk7) drawable;
                    tk7Var.C = null;
                    tk7Var.x();
                    float f = tk7Var.h;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        tk7Var.v(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        tk7Var.w();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            o38Var.a(tk7Var);
                            return;
                        }
                        linkedList2.offer(new zu6(this, z, tk7Var, (byte) 7));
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
                kqa kqaVar = (kqa) obj;
                kqaVar.s();
                searchListener = kqaVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(kqaVar.s);
                    return;
                }
                return;
            case 15:
            case 16:
            case 17:
                return;
            case 18:
                awb awbVar = (awb) obj;
                if (!awbVar.G) {
                    awbVar.Y(awbVar.a.getText().toString(), false);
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
                ((nuc) obj).a(charSequence.toString());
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
