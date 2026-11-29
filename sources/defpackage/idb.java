package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class idb implements CameraView.CameraViewDelegate, fe, lhc, xab, st7, z6d, ecb {
    public final byte a;
    public final seb b;

    public idb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        gs5 H0 = hm.H0(t5dVar, false);
        int i = H0.a;
        seb sebVar = this.b;
        sebVar.Z = i;
        sebVar.a0 = H0.b;
        sebVar.b0 = H0.c;
        sebVar.c0 = H0.d;
        sebVar.n.requestLayout();
        return t5d.b;
    }

    @Override
    public final void a(vg4 vg4Var) {
        zab zabVar;
        nq6 nq6Var;
        if (vg4Var != null && (zabVar = this.b.L1) != null && (nq6Var = zabVar.a1) != null) {
            vg4Var.c(new rk6(nq6Var, (byte) 29));
        }
    }

    @Override
    public final void b(float f) {
        seb sebVar = this.b;
        xdb xdbVar = sebVar.C0;
        if (xdbVar != null) {
            sebVar.U1 = f;
            xdbVar.setZoom(f);
        }
        sebVar.j0(true);
    }

    @Override
    public final void c(final ucb ucbVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, wbb wbbVar, final bab babVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = ucbVar.b;
                seb sebVar = this.b;
                if (sebVar.L1 != null) {
                    sebVar.Y0.x(5, true);
                    sebVar.L1.E0 = ucbVar;
                    int i3 = sebVar.c;
                    int i4 = ycb.a;
                    SerializedData serializedData = new SerializedData(true);
                    ycb.c(serializedData, ucbVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    ycb.c(serializedData2, ucbVar);
                    ye7.t1(i3).Y3.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    zab zabVar = sebVar.L1;
                    zabVar.G0 = z3;
                    zabVar.H0 = z2;
                    zabVar.F0.clear();
                    sebVar.L1.F0.addAll(arrayList);
                    zab zabVar2 = sebVar.L1;
                    zabVar2.l = true;
                    zabVar2.v0 = inputPeer;
                    ArrayList arrayList2 = sebVar.I1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            zab zabVar3 = (zab) obj;
                            zabVar3.E0 = ucbVar;
                            ArrayList arrayList3 = zabVar3.F0;
                            zabVar3.G0 = z3;
                            zabVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            zabVar3.l = true;
                            zabVar3.v0 = inputPeer;
                        }
                    }
                    sebVar.g(new wbb(sebVar, wbbVar, (byte) 2));
                    return;
                }
                return;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final seb sebVar2 = this.b;
                wye.b(strArr, strArr, new rfc() {
                    @Override
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        TLRPC.InputPeer inputPeer2;
                        long e;
                        final seb sebVar3 = seb.this;
                        int i5 = sebVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final bab babVar2 = babVar;
                        if (!booleanValue) {
                            babVar2.run();
                            return;
                        }
                        xdb xdbVar = sebVar3.C0;
                        if (xdbVar != null && !xdbVar.isFrontface()) {
                            z6 = false;
                            z5 = true;
                        } else {
                            z5 = true;
                            z6 = true;
                        }
                        final TL_stories.TL_startLive tL_startLive = new TL_stories.TL_startLive();
                        tL_startLive.noforwards = z2 ^ z5;
                        TLRPC.InputPeer inputPeer3 = inputPeer;
                        if (inputPeer3 == null) {
                            inputPeer2 = new TLRPC.TL_inputPeerSelf();
                        } else {
                            inputPeer2 = inputPeer3;
                        }
                        tL_startLive.peer = inputPeer2;
                        if (inputPeer3 != null && !(inputPeer3 instanceof TLRPC.TL_inputPeerSelf)) {
                            e = fh3.m(inputPeer3);
                        } else {
                            e = aec.h(i5).e();
                        }
                        final long j = e;
                        tL_startLive.privacy_rules.addAll(ucbVar.b);
                        tL_startLive.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tL_startLive.rtmp_stream = z7;
                        tL_startLive.messages_enabled = Boolean.valueOf(z);
                        tL_startLive.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_startLive, new RequestDelegate() {
                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                hm.c3(new fza(seb.this, tLObject, tL_startLive, z7, j, z6, tL_error, babVar2));
                            }
                        });
                    }
                });
                return;
        }
    }

    @Override
    public final Bitmap g(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.L1.L.getAbsolutePath(), options);
    }

    @Override
    public final void onCameraInit() {
        seb sebVar = this.b;
        String B = sebVar.B();
        String str = null;
        if (TextUtils.equals(B, sebVar.E())) {
            B = null;
        }
        if (sebVar.g0 == 0) {
            str = B;
        }
        sebVar.e0(str);
        a7d a7dVar = sebVar.W0;
        if (a7dVar != null) {
            sebVar.U1 = 0.0f;
            a7dVar.b(false, 0.0f);
        }
        sebVar.m0(true);
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        zab zabVar = null;
        seb sebVar = this.b;
        switch (b) {
            case 1:
                sebVar.getClass();
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    sebVar.b.startActivity(intent);
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                zab zabVar2 = sebVar.L1;
                if (zabVar2 != null && !zabVar2.g && ((!zabVar2.n || zabVar2.u) && zabVar2.c)) {
                    ye7.t1(sebVar.c).P1().w.b(sebVar.L1);
                    sebVar.L1 = null;
                } else {
                    zabVar = zabVar2;
                }
                if (zabVar != null && (zabVar.o || zabVar.g || (zabVar.n && !zabVar.u))) {
                    sebVar.p(true);
                    return;
                } else {
                    sebVar.J(0, true);
                    return;
                }
            case 3:
                sebVar.getClass();
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    sebVar.b.startActivity(intent2);
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    sebVar.b.startActivity(intent3);
                    return;
                } catch (Exception e3) {
                    fd4.g(e3, true);
                    return;
                }
            case 6:
                sebVar.getClass();
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    sebVar.b.startActivity(intent4);
                    return;
                } catch (Exception e4) {
                    fd4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = sebVar.c;
                zab zabVar3 = sebVar.L1;
                if (zabVar3 != null) {
                    zabVar3.D0 = ye7.t1(i2).m5();
                    sebVar.W1 = !sebVar.L1.c;
                    sebVar.g(null);
                    sebVar.j();
                    sebVar.k();
                    sebVar.x();
                    zab zabVar4 = sebVar.L1;
                    zabVar4.i(true);
                    zabVar4.C0 = sebVar.d1.getText();
                    sebVar.L1 = null;
                    sebVar.W(zabVar4, true);
                    hs3 hs3Var = ye7.t1(i2).P1().w;
                    if (zabVar4.c) {
                        hs3Var.d(zabVar4);
                    } else {
                        ArrayList arrayList = hs3Var.b;
                        if (!zabVar4.u) {
                            hs3Var.e(zabVar4);
                            zabVar4.b = Utilities.b.nextLong();
                            gs3 gs3Var = new gs3(zabVar4);
                            arrayList.remove(zabVar4);
                            arrayList.add(0, zabVar4);
                            hs3Var.a(gs3Var);
                        }
                    }
                    sebVar.J(0, true);
                    return;
                }
                return;
        }
    }
}
