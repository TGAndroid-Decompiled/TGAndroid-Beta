package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class qf3 implements ufc, j99, ih7 {
    public final byte a;
    public final vf3 b;

    public qf3(vf3 vf3Var, byte b) {
        this.a = b;
        this.b = vf3Var;
    }

    @Override
    public final void b(int r18, org.telegram.tgnet.TLObject r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qf3.b(int, org.telegram.tgnet.TLObject):void");
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        boolean z;
        boolean[] zArr;
        vf3 vf3Var = this.b;
        ebc G = vf3Var.S1.G(i - 1);
        if (G != null) {
            uf3 uf3Var = vf3Var.f2;
            uf3 uf3Var2 = vf3Var.e2;
            uf3 uf3Var3 = vf3Var.d2;
            uf3 uf3Var4 = vf3Var.g2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = vf3Var.r2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !vf3Var.k2;
                vf3Var.k2 = z2;
                ((wnb) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    uf3Var3.g(i5);
                } else if (i4 == 1) {
                    uf3Var2.g(i5);
                    vf3Var.c1();
                } else if (i2 == 3) {
                    uf3Var.g(i5);
                    vf3Var.c1();
                } else if (i4 == 2) {
                    uf3Var4.g(i5);
                }
            } else if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vf3Var.getContext());
                        String M0 = nd6.M0(2131743342, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        ieVar.U = nd6.M0(2131743341, null);
                        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                        ieVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        vf3Var.d1();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        vf3Var.d1();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        vf3Var.d1();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        vf3Var.d1();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        vf3Var.d1();
                    }
                    vf3Var.S1.O(true);
                } else if (i3 == 40) {
                    vf3Var.t2 = !vf3Var.t2;
                    vf3Var.T0();
                    vf3Var.S1.O(true);
                    vf3Var.E0();
                } else if (i2 == 100) {
                    vf3Var.w2 = false;
                    boolean z3 = !vf3Var.x2;
                    vf3Var.x2 = z3;
                    vf3Var.y2 = z3;
                    vf3Var.T0();
                    vf3Var.S1.O(true);
                    vf3Var.E0();
                    vf3Var.c1();
                } else if (i3 == 38) {
                    boolean z4 = vf3Var.b2;
                    vf3Var.b2 = !z4;
                    if (!z4) {
                        zArr = vf3Var.i2;
                    } else {
                        zArr = vf3Var.h2;
                    }
                    if (uf3Var4.g != 0) {
                        uf3Var4.e = zArr;
                        uf3Var4.h();
                        uf3Var4.i();
                    }
                    vf3Var.S1.O(true);
                    vf3Var.d1();
                }
            } else if (i2 == 0) {
                uf3Var3.f();
            } else if (i2 == 1) {
                uf3Var2.f();
                vf3Var.c1();
            } else if (i2 == 3) {
                uf3Var.f();
                vf3Var.c1();
            } else if (i2 == 2) {
                uf3Var4.f();
            } else if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(vf3Var.getContext());
                    String M02 = nd6.M0(2131743342, null);
                    ie ieVar2 = alertDialog$Builder2.a;
                    ieVar2.S = M02;
                    ieVar2.U = nd6.M0(2131743341, null);
                    alertDialog$Builder2.j(nd6.M0(2131747526, null), null);
                    ieVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    vf3Var.d1();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        vf3Var.d1();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        vf3Var.d1();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        vf3Var.d1();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        vf3Var.d1();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        vf3Var.d1();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        vf3Var.d1();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            vf3Var.d1();
                        } else if (i2 == 14) {
                            if (!tL_chatBannedRights.send_plain && !vf3Var.q2.send_plain) {
                                tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                                vf3Var.d1();
                            } else {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= vf3Var.S1.E.size()) {
                                        break;
                                    }
                                    ebc G2 = vf3Var.S1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        xa9 L = vf3Var.n1.L(i6 + 1);
                                        if (L != null) {
                                            View view2 = L.a;
                                            float f3 = -vf3Var.A2;
                                            vf3Var.A2 = f3;
                                            hm.A3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                xx0.APP_ERROR.a();
                                return;
                            }
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            vf3Var.d1();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                vf3Var.x2 = !vf3Var.x2;
                                vf3Var.c1();
                            } else if (i2 == 102) {
                                vf3Var.y2 = !vf3Var.y2;
                                vf3Var.Y0();
                            }
                        }
                        z = true;
                    }
                }
                vf3Var.S1.O(z);
            }
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        vf3 vf3Var = this.b;
        switch (b) {
            case 5:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(zv1.ha(j));
                }
                vf3Var.dismiss();
                return;
            default:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.presentFragment(zv1.ha(j));
                }
                vf3Var.dismiss();
                return;
        }
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
