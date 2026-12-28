package defpackage;

import android.content.ContentProviderOperation;
import android.content.Context;
import android.content.OperationApplicationException;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import android.provider.ContactsContract;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;
public final class ls7 extends dz0 implements AdapterView.OnItemSelectedListener {
    public String A1;
    public boolean B1;
    public String C1;
    public String D1;
    public final e E1;
    public final int F1;
    public final ks7 G1;
    public final View H1;
    public final ks7 I1;
    public final ImageView J1;
    public final ji2 K1;
    public final TextView L1;
    public final LinearLayout M1;
    public int N1;
    public final vy0 O1;
    public final TextView P1;
    public final RadialProgressView Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public String T1;
    public int U1;
    public int V1;
    public boolean W1;
    public final LinearLayout k1;
    public final e38 l1;
    public final e38 m1;
    public final FrameLayout n1;
    public final View o1;
    public final v61 p1;
    public final e38 q1;
    public final f38 r1;
    public final kd6 s1;
    public final ArrayList t1;
    public final HashMap u1;
    public final HashMap v1;
    public boolean w1;
    public boolean x1;
    public boolean y1;
    public boolean z1;

    public ls7(org.telegram.ui.ActionBar.e r26, android.content.Context r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ls7.<init>(org.telegram.ui.ActionBar.e, android.content.Context):void");
    }

    public static String A0(LaunchActivity launchActivity, qzc qzcVar, String str) {
        HashMap hashMap = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(launchActivity.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                hashMap.put(split[0], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        if (!str.startsWith("+")) {
            if (qzcVar != null && !TextUtils.isEmpty(qzcVar.phone)) {
                String str2 = qzcVar.phone;
                for (int i = 4; i >= 1; i--) {
                    String substring = str2.substring(0, i);
                    if (((String) hashMap.get(substring)) != null) {
                        return ss6.o("+", substring, str);
                    }
                }
            } else {
                return "+".concat(str);
            }
        }
        return str;
    }

    public final void B0(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        vy0 vy0Var = this.O1;
        if (isEmpty) {
            ViewPropertyAnimator animate = vy0Var.animate();
            h63 h63Var = h63.f;
            animate.setInterpolator(h63Var).translationY(nm.M(30.0f)).setDuration(150L);
            this.S1.animate().setInterpolator(h63Var).translationX(-nm.M(30.0f)).setDuration(150L);
            this.G1.animate().setInterpolator(h63Var).translationX(-nm.M(30.0f)).setDuration(150L);
            return;
        }
        vy0Var.animate().setInterpolator(nm.H).translationY(0.0f).setDuration(350L).start();
        ViewPropertyAnimator animate2 = this.S1.animate();
        h63 h63Var2 = h63.f;
        animate2.setInterpolator(h63Var2).translationX(0.0f).setDuration(150L);
        this.G1.animate().setInterpolator(h63Var2).translationX(0.0f).setDuration(150L);
        this.O1.setText(charSequence);
    }

    public final void C0(java.lang.String r13, defpackage.b03 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ls7.C0(java.lang.String, b03):void");
    }

    public final void D0(String str, boolean z) {
        String country;
        this.A1 = str;
        this.B1 = z;
        if (!TextUtils.isEmpty(str)) {
            qzc f = b6f.h(this.a).f();
            if (this.A1.startsWith("+")) {
                this.G1.setText(this.A1.substring(1));
            } else if (!this.B1 && f != null && !TextUtils.isEmpty(f.phone)) {
                String str2 = f.phone;
                int i = 4;
                while (true) {
                    if (i >= 1) {
                        List list = (List) this.u1.get(str2.substring(0, i));
                        if (list != null && list.size() > 0) {
                            String str3 = ((b03) list.get(0)).c;
                            this.G1.setText(str3);
                            if (str3.endsWith("0") && this.A1.startsWith("0")) {
                                this.A1 = this.A1.substring(1);
                            }
                        } else {
                            i--;
                        }
                    } else {
                        Context context = a.b;
                        if (context != null) {
                            country = ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US);
                        } else {
                            country = Locale.getDefault().getCountry();
                        }
                        this.G1.setText(country);
                        if (country.endsWith("0") && this.A1.startsWith("0")) {
                            this.A1 = this.A1.substring(1);
                        }
                    }
                }
                this.I1.setText(this.A1);
            } else {
                this.G1.setText(this.A1);
            }
            this.A1 = null;
        }
    }

    public final void E0(boolean z) {
        float f;
        ViewPropertyAnimator animate = this.M1.animate();
        float f2 = 0.0f;
        if (z) {
            f = -nm.M(21.33f);
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator translationY = animate.translationY(f);
        h63 h63Var = h63.h;
        vs8.u(translationY, h63Var, 420L);
        ViewPropertyAnimator animate2 = this.n1.animate();
        if (z) {
            f2 = -nm.M(10.665f);
        }
        animate2.translationY(f2).setInterpolator(h63Var).setDuration(420L).start();
    }

    public final void F0(boolean z) {
        int i;
        float f;
        int i2;
        float f2;
        float f3;
        float f4;
        boolean z2 = this.K1.a.q;
        final boolean z3 = !z2;
        float f5 = 0.0f;
        int i3 = 0;
        v61 v61Var = this.p1;
        if (z) {
            v61Var.setVisibility(0);
            ViewPropertyAnimator animate = this.p1.animate();
            if (!z2) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f3);
            h63 h63Var = h63.h;
            alpha.setInterpolator(h63Var).setDuration(420L).withEndAction(new Runnable(this) {
                public final ls7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z4 = z3;
                    ls7 ls7Var = this.b;
                    switch (b) {
                        case 0:
                            if (!z4) {
                                ls7Var.p1.setVisibility(4);
                                return;
                            }
                            return;
                        case 1:
                            if (!z4) {
                                ls7Var.o1.setVisibility(4);
                                return;
                            }
                            return;
                        default:
                            if (z4) {
                                ls7Var.q1.setVisibility(4);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            this.o1.setVisibility(0);
            ViewPropertyAnimator animate2 = this.o1.animate();
            if (!z2) {
                f4 = 1.0f;
            } else {
                f4 = 0.0f;
            }
            animate2.alpha(f4).setInterpolator(h63Var).setDuration(420L).withEndAction(new Runnable(this) {
                public final ls7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z4 = z3;
                    ls7 ls7Var = this.b;
                    switch (b) {
                        case 0:
                            if (!z4) {
                                ls7Var.p1.setVisibility(4);
                                return;
                            }
                            return;
                        case 1:
                            if (!z4) {
                                ls7Var.o1.setVisibility(4);
                                return;
                            }
                            return;
                        default:
                            if (z4) {
                                ls7Var.q1.setVisibility(4);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            this.q1.setVisibility(0);
            ViewPropertyAnimator animate3 = this.q1.animate();
            if (z2) {
                f5 = 1.0f;
            }
            animate3.alpha(f5).setInterpolator(h63Var).setDuration(420L).withEndAction(new Runnable(this) {
                public final ls7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z4 = z3;
                    ls7 ls7Var = this.b;
                    switch (b) {
                        case 0:
                            if (!z4) {
                                ls7Var.p1.setVisibility(4);
                                return;
                            }
                            return;
                        case 1:
                            if (!z4) {
                                ls7Var.o1.setVisibility(4);
                                return;
                            }
                            return;
                        default:
                            if (z4) {
                                ls7Var.q1.setVisibility(4);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        v61Var.animate().cancel();
        if (!z2) {
            i = 0;
        } else {
            i = 4;
        }
        this.p1.setVisibility(i);
        if (!z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.p1.setAlpha(f);
        this.o1.animate().cancel();
        if (!z2) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.o1.setVisibility(i2);
        if (!z2) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        this.o1.setAlpha(f2);
        this.q1.animate().cancel();
        if (!z2) {
            i3 = 4;
        }
        this.q1.setVisibility(i3);
        if (z2) {
            f5 = 1.0f;
        }
        this.q1.setAlpha(f5);
    }

    public final void G0(String str) {
        if (this.U1 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.U1, true);
            this.U1 = -1;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        kd6 kd6Var = this.s1;
        ImageView imageView = this.J1;
        if (isEmpty) {
            vs8.u(imageView.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f), h63.h, 420L);
            kd6Var.setText("");
            E0(true);
            return;
        }
        vs8.u(imageView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), h63.h, 420L);
        imageView.setImageDrawable(new xj2(nm.M(30.0f), nm.M(3.0f), aje.u0(aje.g5, this.K0)));
        kd6Var.setText("");
        E0(true);
        aa5 aa5Var = new aa5(this, str, (byte) 14);
        rxb rxbVar = (rxb) hx2.r(this.a).o0.get(sf8.i(str, false));
        if (rxbVar != null) {
            qzc b2 = gj7.w1(this.a).b2(Long.valueOf(rxbVar.user_id));
            if (b2 != null) {
                aa5Var.a(b2);
                return;
            } else {
                xl7.b0(this.a).a.b(new jg7(this, rxbVar, aa5Var, (byte) 14));
                return;
            }
        }
        ?? tLMethod = new TLMethod();
        tLMethod.phone = sf8.i(str, false);
        this.U1 = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new eh7(this, aa5Var, (byte) 1));
    }

    public final void H0() {
        String replaceAll = (this.G1.getText().toString() + this.I1.getText().toString()).replaceAll("[^\\d]+", "");
        boolean z = false;
        for (int min = Math.min(3, replaceAll.length()); min >= 0; min--) {
            String substring = replaceAll.substring(0, min);
            List list = (List) this.u1.get(substring);
            if (list != null && !list.isEmpty()) {
                List list2 = (List) this.v1.get(substring);
                if (list2 != null && !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (replaceAll.length() - min >= ((String) it.next()).replace(" ", "").length()) {
                            z = true;
                            break;
                        }
                    }
                }
            }
            if (z) {
                break;
            }
        }
        String str = this.T1;
        if (!z) {
            if (!TextUtils.isEmpty(str)) {
                this.T1 = null;
                G0(null);
            }
        } else if (!TextUtils.equals(str, replaceAll)) {
            this.T1 = replaceAll;
            G0(replaceAll);
        }
    }

    @Override
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        int i = aje.A6;
        arrayList.add(new eke(this.l1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.m1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        int i2 = aje.e6;
        arrayList.add(new eke(this.G1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        int i3 = aje.f6;
        arrayList.add(new eke(this.G1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke(this.I1, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.B6));
        arrayList.add(new eke(this.I1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.I1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i3));
        return arrayList;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        nm.i3(new gs7(this, (byte) 0), 50L);
    }

    @Override
    public final void m0() {
        int themedColor;
        super.m0();
        try {
            RadialProgressView radialProgressView = this.Q1;
            e eVar = this.E1;
            if (radialProgressView != null && eVar != null) {
                radialProgressView.setProgressColor(eVar.getThemedColor(aje.Bi));
            }
            FrameLayout frameLayout = this.R1;
            if (frameLayout != null && eVar != null && ((themedColor = eVar.getThemedColor(aje.xi)) != this.V1 || this.W1 != aje.I.o())) {
                this.W1 = aje.I.o();
                this.V1 = themedColor;
                aje.G1(frameLayout.getBackground(), themedColor, false);
                aje.G1(frameLayout.getBackground(), sie.b(themedColor), true);
                frameLayout.invalidate();
            }
            ImageView imageView = this.J1;
            if (imageView != null && (imageView.getDrawable() instanceof xj2)) {
                ((xj2) imageView.getDrawable()).b(aje.u0(aje.g5, this.K0));
                imageView.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.y1) {
            this.y1 = false;
            return;
        }
        this.w1 = true;
        this.G1.setText(((b03) this.t1.get(i)).c);
        this.w1 = false;
    }

    @Override
    public final void show() {
        super.show();
        this.l1.getEditText().requestFocus();
        this.l1.getEditText().setSelection(this.l1.getEditText().length());
        nm.i3(new gs7(this, (byte) 1), 50L);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.y7));
        hashSet.add(Integer.valueOf(aje.x7));
        hashSet.add(Integer.valueOf(aje.f6));
        hashSet.add(Integer.valueOf(aje.B6));
    }

    public final void z0() {
        String str;
        this.z1 = true;
        nm.Y3(this.P1, false, 0.5f, true, true);
        nm.Y3(this.Q1, true, 0.5f, true, true);
        String str2 = "+" + this.G1.getText().toString() + this.I1.getText().toString();
        String obj = this.l1.getEditText().getText().toString();
        String obj2 = this.m1.getEditText().getText().toString();
        e38 e38Var = this.q1;
        if (e38Var.getVisibility() == 0) {
            str = e38Var.getEditText().getText().toString();
        } else {
            str = "";
        }
        ltd ltdVar = new ltd();
        ?? tLObject = new TLObject();
        tLObject.first_name = obj;
        tLObject.last_name = obj2;
        tLObject.phone = str2;
        if (!TextUtils.isEmpty(str)) {
            tLObject.flags |= 1;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            tLObject.note = tL_textWithEntities;
            tL_textWithEntities.text = str;
        }
        ltdVar.contacts.add(tLObject);
        ConnectionsManager.getInstance(this.a).bindRequestToGuid(ConnectionsManager.getInstance(this.a).sendRequest(ltdVar, new me5(this, tLObject, ltdVar, (byte) 23), 2), this.F1);
        if (this.K1.a.q) {
            Context context = getContext();
            ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
            ContentProviderOperation.Builder newInsert = ContentProviderOperation.newInsert(ContactsContract.RawContacts.CONTENT_URI);
            newInsert.withValue("account_type", null);
            newInsert.withValue("account_name", null);
            arrayList.add(newInsert.build());
            Uri uri = ContactsContract.Data.CONTENT_URI;
            ContentProviderOperation.Builder withValue = ContentProviderOperation.newInsert(uri).withValueBackReference("raw_contact_id", 0).withValue("mimetype", "vnd.android.cursor.item/name");
            if (!TextUtils.isEmpty(obj)) {
                withValue = withValue.withValue("data2", obj);
            }
            if (!TextUtils.isEmpty(obj2)) {
                withValue = withValue.withValue("data2", obj2);
            }
            arrayList.add(withValue.build());
            if (!str2.isEmpty()) {
                arrayList.add(ContentProviderOperation.newInsert(uri).withValueBackReference("raw_contact_id", 0).withValue("mimetype", "vnd.android.cursor.item/phone_v2").withValue("data1", str2).withValue("data2", 2).build());
            }
            try {
                context.getContentResolver().applyBatch("com.android.contacts", arrayList);
            } catch (OperationApplicationException | RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
