package defpackage;

import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
public final class cs6 implements ve, ag4, tx6, ls4, srb, za7, fy2, rc7, oc7, NativeLifecycleLock.NativeDisposer, eo9, bl, kw7, ky6, ohe, tz5, nda, k78 {
    public final byte a;
    public final Object b;

    public cs6(vra vraVar) {
        this.a = (byte) 8;
        Bundle bundle = Bundle.EMPTY;
        this.b = vraVar;
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        jk7 jk7Var = (jk7) this.b;
        if (z) {
            long j = i;
            if (jk7Var.v1 != j) {
                jk7Var.v1 = j;
                jk7Var.p1.setText(jk7.B0(j));
            }
            jk7Var.A0(true);
        }
    }

    @Override
    public final fv6 F() {
        return null;
    }

    @Override
    public final fv6 H() {
        return null;
    }

    @Override
    public final boolean J(int i) {
        return true;
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                nw6 nw6Var = (nw6) obj;
                nw6Var.setScaleX(an.V1(1.0f, 1.019f, f));
                nw6Var.setScaleY(an.V1(1.0f, 1.019f, f));
                return;
            default:
                ((xz6) obj).k0();
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        ((kx8) obj).a((jw8) this.b);
    }

    @Override
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override
    public final Object c(Object obj, Object obj2) {
        return j0h.b((List) ((Collection) obj2), new gy6(((xw7) this.b).f, obj));
    }

    @Override
    public final void d(y97 y97Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                Bundle bundle = Bundle.EMPTY;
                y97Var.a(i, (vra) obj);
                return;
            default:
                y97Var.f(i, (vw8) obj);
                return;
        }
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                ((MediaSource) obj).lambda$dispose$2(j);
                return;
            default:
                MediaStream.j((MediaStream) obj, j);
                return;
        }
    }

    @Override
    public final boolean e(int i, View view) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                final gk7 gk7Var = (gk7) obj;
                if (i >= gk7Var.M && i < gk7Var.N) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final vh7 vh7Var = (vh7) gk7Var.y.get(i - gk7Var.M);
                    final long E0 = vh7.E0(vh7Var.k);
                    final boolean D = dm3.D(E0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gk7Var.getResourceProvider(), gk7Var.getParentActivity());
                    if (vh7Var.I4()) {
                        if (D) {
                            i2 = 2131747351;
                        } else {
                            i2 = 2131747376;
                        }
                        arrayList.add(qo6.M0(i2, null));
                        if (D) {
                            i3 = 2131232281;
                        } else {
                            i3 = 2131232103;
                        }
                        arrayList3.add(Integer.valueOf(i3));
                    } else {
                        w50.t(null, 2131742996, arrayList, 2131232270, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = an.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i4 = 0; i4 < size; i4++) {
                        iArr[i4] = ((Integer) arrayList3.get(i4)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                        @Override
                        public final void onClick(DialogInterface dialogInterface, int i5) {
                            e ra;
                            vh7 vh7Var2 = vh7Var;
                            boolean I4 = vh7Var2.I4();
                            e eVar = gk7.this;
                            boolean z = D;
                            long j = E0;
                            if (I4) {
                                if (z) {
                                    ra = ProfileActivity.m3(j);
                                } else {
                                    ra = rx1.ra(j);
                                }
                                eVar.presentFragment(ra);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", vh7Var2.i1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new rx1(bundle));
                            }
                        }
                    };
                    df dfVar = alertDialog$Builder.a;
                    dfVar.T = charSequenceArr;
                    dfVar.U = iArr;
                    dfVar.Q = onClickListener;
                    gk7Var.showDialog(dfVar);
                }
                return false;
            default:
                v58 v58Var = (v58) obj;
                if (view instanceof u58) {
                    u58 u58Var = (u58) view;
                    v58Var.k0(u58Var.e);
                    u58Var.performHapticFeedback(0);
                }
                return false;
        }
    }

    @Override
    public final void e0(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final TLRPC.Document f(TLRPC.Document document) {
        ay6 ay6Var = (ay6) this.b;
        ay6Var.b();
        w5c j = ay6Var.j();
        TLRPC.Document[] documentArr = {j.index, j.style, j.glyphs};
        for (int i = 0; i < 3; i++) {
            TLRPC.Document document2 = documentArr[i];
            if (document2.id == document.id) {
                return document2;
            }
        }
        po6.o("MAP_DOCUMENT_GONE");
        return null;
    }

    @Override
    public final void g(kx8 kx8Var, z97 z97Var) {
        ((fy2) this.b).accept(kx8Var);
    }

    @Override
    public final void h(float f) {
        u07 u07Var = (u07) this.b;
        pke pkeVar = u07Var.i1.b;
        if (pkeVar.f != f) {
            pkeVar.f = f;
            pkeVar.c(false);
        }
        u07Var.G0(u07Var.g0);
    }

    @Override
    public final Bitmap i(BitmapFactory.Options options) {
        t17 t17Var = (t17) this.b;
        String str = t17Var.i;
        if (str == null) {
            str = t17Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 20:
                hub hubVar = (hub) obj3;
                lce lceVar = (lce) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                int i = lceVar.d;
                urb urbVar = (urb) lceVar.H;
                hubVar.d(false, true);
                lvb lvbVar = hubVar.S;
                if (urbVar != lvbVar.O1 && !lvbVar.b2) {
                    lvbVar.h1.setSelected(i);
                    lvbVar.b2 = true;
                    xr7 xr7Var = new xr7(lvbVar, i, (byte) 27);
                    qub qubVar = lvbVar.z1;
                    urb urbVar2 = lvbVar.O1;
                    if (qubVar != null && urbVar2 != null) {
                        if (!qubVar.l0()) {
                            xr7Var.run();
                            return;
                        }
                        urbVar2.f();
                        boolean l0 = qubVar.l0();
                        Utilities.g.b(new goa(lvbVar, qubVar, urbVar2.i0, urbVar2.j0, urbVar2, qubVar.s0.getPainting().E, l0, xr7Var, (byte) 2));
                        return;
                    }
                    xr7Var.run();
                    return;
                }
                return;
            default:
                ga8 ga8Var = (ga8) obj3;
                lce lceVar2 = (lce) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                float floatValue = ((Float) serializable).floatValue();
                Float f3 = (Float) serializable2;
                int i2 = lceVar2.d;
                if (i2 == -1) {
                    boolean z = !ga8Var.d;
                    ga8Var.d = z;
                    ((lod) view2).setChecked(z);
                    ga8Var.a.j3.O(true);
                    ga8Var.i0(true);
                    return;
                } else if (i2 == -2) {
                    ?? eVar = new e(null);
                    eVar.n = ga8Var.n;
                    eVar.c = new ee5(ga8Var, view2, (byte) 19);
                    ga8Var.presentFragment((e) eVar);
                    return;
                } else if (lceVar2.a == 5 && i2 >= 0 && i2 < ga8Var.f.length) {
                    if (!qo6.a0 ? floatValue >= view2.getMeasuredWidth() - an.M(76.0f) : floatValue <= an.M(76.0f)) {
                        if (ga8Var.f[lceVar2.d].isEmpty()) {
                            ((p48) view2).setChecked(true);
                            ga8Var.f[lceVar2.d].add(new fa8(0, 1439));
                            ga8Var.h0(lceVar2.d);
                        } else {
                            ga8Var.f[lceVar2.d].clear();
                            ((p48) view2).setChecked(false);
                        }
                        ((p48) view2).setValue(ga8.l0(ga8Var.f[lceVar2.d]));
                        ga8Var.i0(true);
                        return;
                    }
                    int i3 = (lceVar2.d + 6) % 7;
                    int i4 = 0;
                    for (int i5 = 0; i5 < ga8Var.f[i3].size(); i5++) {
                        if (((fa8) ga8Var.f[i3].get(i5)).b > i4) {
                            i4 = ((fa8) ga8Var.f[i3].get(i5)).b;
                        }
                    }
                    int max = Math.max(0, i4 - 1439);
                    int i6 = (lceVar2.d + 1) % 7;
                    int i7 = 1440;
                    for (int i8 = 0; i8 < ga8Var.f[i6].size(); i8++) {
                        if (((fa8) ga8Var.f[i6].get(i8)).a < i7) {
                            i7 = ((fa8) ga8Var.f[i6].get(i8)).a;
                        }
                    }
                    int i9 = i7 + 1439;
                    CharSequence charSequence = lceVar2.m;
                    ArrayList arrayList = ga8Var.f[lceVar2.d];
                    int i10 = 0;
                    for (int i11 = 0; i11 < 7; i11++) {
                        ArrayList arrayList2 = ga8Var.f[i11];
                        if (arrayList2 != null) {
                            i10 = Math.max(1, arrayList2.size()) + i10;
                        }
                    }
                    ja8 ja8Var = new ja8(charSequence, arrayList, max, i9, 28 - i10);
                    ja8Var.f = new s28(ga8Var, (byte) 7);
                    ja8Var.h = new y18(ga8Var, lceVar2, (byte) 15);
                    ga8Var.presentFragment(ja8Var);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void k(int i) {
        n58 n58Var = (n58) this.b;
        if (n58Var.f == null && !n58Var.h.e()) {
            n58Var.n.c.c();
        }
        n58Var.f();
    }

    @Override
    public final Object l(ab7 ab7Var, z97 z97Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                oc7 oc7Var = (oc7) obj;
                if (ab7Var.i()) {
                    return i06.b;
                }
                ab7Var.t();
                oc7Var.g(ab7Var.t, z97Var);
                uc7.W(ab7Var, z97Var, i, new usa(0));
                return i06.b;
            default:
                return ab7Var.o(z97Var, t06.u((l67) obj), -1, -9223372036854775807L);
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        d4a d4aVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                js6 js6Var = (js6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", js6Var.M);
                bundle.putString("ephone", js6Var.N);
                bundle.putString("phoneFormated", js6Var.P);
                ?? tLMethod = new TLMethod();
                tLMethod.phone_number = js6Var.P;
                tLMethod.phone_code_hash = js6Var.Q;
                js6Var.d0.getConnectionsManager().sendRequest(tLMethod, new zr6(js6Var, bundle, tLMethod, (byte) 1), 10);
                return;
            case 1:
                rs6 rs6Var = (rs6) obj;
                rs6Var.H.f2(rs6Var.s, rs6Var.w, rs6Var.x);
                return;
            case 2:
                kt6 kt6Var = (kt6) obj;
                xu6 xu6Var = kt6Var.K;
                xu6Var.R1(0, true);
                ?? tLMethod2 = new TLMethod();
                tLMethod2.reason = "Forgot password";
                ConnectionsManager.getInstance(xu6.Q0(xu6Var)).sendRequest(tLMethod2, new lk5(kt6Var, (byte) 5), 10);
                return;
            case 25:
                ((p58) obj).run();
                return;
            default:
                v58 v58Var = ((s58) obj).b;
                SparseArray sparseArray = v58Var.M;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    t58 t58Var = (t58) sparseArray.valueAt(i2);
                    TLRPC.Document document = t58Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        c4a c4aVar = v58Var.getMediaDataController().D0;
                        TLRPC.Document document2 = t58Var.e;
                        ArrayList arrayList2 = c4aVar.e;
                        if (document2 != null) {
                            if (!c4aVar.f) {
                                c4aVar.f(true);
                                c4aVar.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((b4a) arrayList2.get(i3)).a != null && ((b4a) arrayList2.get(i3)).a.id == document2.id) {
                                        arrayList2.remove(i3);
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    if (t58Var.g != null && (d4aVar = (d4a) v58Var.getMediaDataController().d0.get(t58Var.g)) != null) {
                        d4aVar.c = true;
                        d4aVar.a();
                        int i4 = d4aVar.a;
                        hk4 I = hk4.I(i4);
                        String str = d4aVar.b;
                        I.b(str, false);
                        q57.e0(i4).l1(str, null, true);
                    }
                    if (t58Var == v58Var.K) {
                        v58Var.Q = null;
                        v58Var.K = (t58) v58Var.b.get(0);
                        v58Var.L = true;
                    }
                    v58Var.a.remove(t58Var);
                    v58Var.c.remove(t58Var);
                }
                v58Var.getMediaDataController().D0.h();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i5);
                    ?? tLMethod3 = new TLMethod();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tLMethod3.id = tL_inputDocument;
                    tL_inputDocument.id = document3.id;
                    tL_inputDocument.access_hash = document3.access_hash;
                    byte[] bArr = document3.file_reference;
                    tL_inputDocument.file_reference = bArr;
                    if (bArr == null) {
                        tL_inputDocument.file_reference = new byte[0];
                    }
                    tLMethod3.unsave = true;
                    v58Var.getConnectionsManager().sendRequest(tLMethod3, new cj2((byte) 0));
                }
                v58Var.l0();
                v58Var.q0();
                v58Var.e.f();
                dfVar.dismiss();
                return;
        }
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (z && !TextUtils.isEmpty(musicPlayerService.n)) {
            vh7 vh7Var = MediaController.x().y0;
            if (vh7Var != null) {
                musicPlayerService.a(vh7Var, true);
            }
            musicPlayerService.n = null;
        }
    }

    public cs6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void L(ArrayList arrayList) {
    }

    @Override
    public final void v(ImageReceiver imageReceiver) {
    }

    private final void a(float f, int i) {
    }

    private final void m(float f, int i) {
    }

    @Override
    public final void N(int i, Drawable drawable) {
    }
}
