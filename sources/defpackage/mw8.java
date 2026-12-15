package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.PrivacySettingsActivity;
public final class mw8 extends cg9 {
    public final Context c;
    public final PrivacySettingsActivity d;

    public mw8(PrivacySettingsActivity privacySettingsActivity, Context context) {
        this.d = privacySettingsActivity;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int b = eh9Var.b();
        PrivacySettingsActivity privacySettingsActivity = this.d;
        i = privacySettingsActivity.passcodeRow;
        if (b != i) {
            i2 = privacySettingsActivity.passwordRow;
            if (b != i2) {
                i3 = privacySettingsActivity.passkeysRow;
                if (b != i3) {
                    i4 = privacySettingsActivity.blockedRow;
                    if (b != i4 && b != privacySettingsActivity.s) {
                        i5 = privacySettingsActivity.secretWebpageRow;
                        if (b != i5) {
                            i6 = privacySettingsActivity.webSessionsRow;
                            if (b != i6 && (b != privacySettingsActivity.n || privacySettingsActivity.getContactsController().t(1))) {
                                i7 = privacySettingsActivity.lastSeenRow;
                                if (b != i7 || privacySettingsActivity.getContactsController().t(0)) {
                                    i8 = privacySettingsActivity.callsRow;
                                    if (b != i8 || privacySettingsActivity.getContactsController().t(2)) {
                                        i9 = privacySettingsActivity.profilePhotoRow;
                                        if (b != i9 || privacySettingsActivity.getContactsController().t(4)) {
                                            i10 = privacySettingsActivity.bioRow;
                                            if (b != i10 || privacySettingsActivity.getContactsController().t(9)) {
                                                i11 = privacySettingsActivity.musicRow;
                                                if (b != i11 || privacySettingsActivity.getContactsController().t(14)) {
                                                    i12 = privacySettingsActivity.birthdayRow;
                                                    if (b != i12 || privacySettingsActivity.getContactsController().t(11)) {
                                                        i13 = privacySettingsActivity.giftsRow;
                                                        if (b != i13 || privacySettingsActivity.getContactsController().t(12)) {
                                                            i14 = privacySettingsActivity.forwardsRow;
                                                            if (b != i14 || privacySettingsActivity.getContactsController().t(5)) {
                                                                i15 = privacySettingsActivity.phoneNumberRow;
                                                                if (b != i15 || privacySettingsActivity.getContactsController().t(6)) {
                                                                    i16 = privacySettingsActivity.voicesRow;
                                                                    if (b != i16 || privacySettingsActivity.getContactsController().t(8)) {
                                                                        i17 = privacySettingsActivity.noncontactsRow;
                                                                        if (b != i17) {
                                                                            i18 = privacySettingsActivity.deleteAccountRow;
                                                                            if (b != i18 || privacySettingsActivity.getContactsController().H != 2) {
                                                                                i19 = privacySettingsActivity.newChatsRow;
                                                                                if (b != i19 || privacySettingsActivity.getContactsController().G != 2) {
                                                                                    i20 = privacySettingsActivity.emailLoginRow;
                                                                                    if (b != i20) {
                                                                                        i21 = privacySettingsActivity.paymentsClearRow;
                                                                                        if (b != i21) {
                                                                                            i22 = privacySettingsActivity.secretMapRow;
                                                                                            if (b != i22) {
                                                                                                i23 = privacySettingsActivity.contactsSyncRow;
                                                                                                if (b != i23 && b != privacySettingsActivity.H) {
                                                                                                    i24 = privacySettingsActivity.contactsDeleteRow;
                                                                                                    if (b != i24) {
                                                                                                        i25 = privacySettingsActivity.contactsSuggestRow;
                                                                                                        if (b != i25) {
                                                                                                            i26 = privacySettingsActivity.autoDeleteMesages;
                                                                                                            if (b != i26 && b != privacySettingsActivity.I) {
                                                                                                                return false;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                return true;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override
    public final int b() {
        return this.d.P;
    }

    @Override
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        PrivacySettingsActivity privacySettingsActivity = this.d;
        if (i != privacySettingsActivity.H) {
            i2 = privacySettingsActivity.lastSeenRow;
            if (i != i2) {
                i3 = privacySettingsActivity.phoneNumberRow;
                if (i != i3) {
                    i4 = privacySettingsActivity.deleteAccountRow;
                    if (i != i4) {
                        i5 = privacySettingsActivity.webSessionsRow;
                        if (i != i5 && i != privacySettingsActivity.n) {
                            i6 = privacySettingsActivity.paymentsClearRow;
                            if (i != i6) {
                                i7 = privacySettingsActivity.secretMapRow;
                                if (i != i7) {
                                    i8 = privacySettingsActivity.contactsDeleteRow;
                                    if (i != i8 && i != privacySettingsActivity.I) {
                                        if (i != privacySettingsActivity.h && i != privacySettingsActivity.F && i != privacySettingsActivity.r && i != privacySettingsActivity.w && i != privacySettingsActivity.O && i != privacySettingsActivity.J && i != privacySettingsActivity.M && i != privacySettingsActivity.y) {
                                            if (i != 0 && i != privacySettingsActivity.E && i != privacySettingsActivity.f && i != privacySettingsActivity.N && i != privacySettingsActivity.G && i != privacySettingsActivity.L && i != privacySettingsActivity.x) {
                                                i9 = privacySettingsActivity.secretWebpageRow;
                                                if (i != i9) {
                                                    i10 = privacySettingsActivity.contactsSyncRow;
                                                    if (i != i10) {
                                                        i11 = privacySettingsActivity.contactsSuggestRow;
                                                        if (i != i11) {
                                                            i12 = privacySettingsActivity.newChatsRow;
                                                            if (i != i12) {
                                                                if (i != privacySettingsActivity.K) {
                                                                    i13 = privacySettingsActivity.autoDeleteMesages;
                                                                    if (i != i13 && i != privacySettingsActivity.s) {
                                                                        i14 = privacySettingsActivity.emailLoginRow;
                                                                        if (i != i14) {
                                                                            i15 = privacySettingsActivity.passwordRow;
                                                                            if (i != i15) {
                                                                                i16 = privacySettingsActivity.passkeysRow;
                                                                                if (i != i16) {
                                                                                    i17 = privacySettingsActivity.passcodeRow;
                                                                                    if (i != i17) {
                                                                                        i18 = privacySettingsActivity.blockedRow;
                                                                                        if (i == i18) {
                                                                                            return 5;
                                                                                        }
                                                                                        return 0;
                                                                                    }
                                                                                    return 5;
                                                                                }
                                                                                return 5;
                                                                            }
                                                                            return 5;
                                                                        }
                                                                        return 5;
                                                                    }
                                                                    return 5;
                                                                }
                                                                return 4;
                                                            }
                                                            return 3;
                                                        }
                                                        return 3;
                                                    }
                                                    return 3;
                                                }
                                                return 3;
                                            }
                                            return 2;
                                        }
                                        return 1;
                                    }
                                    return 0;
                                }
                                return 0;
                            }
                            return 0;
                        }
                        return 0;
                    }
                    return 0;
                }
                return 0;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        String M0;
        boolean z2;
        CharSequence A0;
        int i18;
        boolean z3;
        CharSequence B0;
        boolean z4;
        int i19;
        boolean z5;
        boolean z6;
        String B02;
        String B03;
        String B04;
        String B05;
        float f;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean z7;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        String str;
        String M02;
        String str2;
        String str3;
        int i30;
        String str4;
        boolean z8;
        String str5;
        String str6;
        String M03;
        String str7;
        int i31 = eh9Var.f;
        byte b = 16;
        String str8 = null;
        boolean z9 = false;
        boolean z10 = true;
        if (i31 != 0) {
            if (i31 != 1) {
                if (i31 != 2) {
                    if (i31 != 3) {
                        if (i31 == 5) {
                            View view = eh9Var.a;
                            wub wubVar = (wub) view;
                            if (view.getTag() != null && ((Integer) eh9Var.a.getTag()).intValue() == i) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            eh9Var.a.setTag(Integer.valueOf(i));
                            wubVar.setPrioritizeTitleOverValue(false);
                            i24 = this.d.autoDeleteMesages;
                            PrivacySettingsActivity privacySettingsActivity = this.d;
                            if (i == i24) {
                                int i32 = privacySettingsActivity.getUserConfig().q0;
                                if (i32 == -1) {
                                    str7 = null;
                                    z9 = true;
                                } else {
                                    if (i32 > 0) {
                                        M03 = hi6.c0(i32 * 60);
                                    } else {
                                        M03 = hi6.M0(2131747081, "PasswordOff");
                                    }
                                    str7 = M03;
                                }
                                wubVar.u(hi6.M0(2131753836, "AutoDeleteMessages"), str7, true, 2131232027, true);
                            } else {
                                String str9 = "";
                                if (i != privacySettingsActivity.s) {
                                    i25 = privacySettingsActivity.emailLoginRow;
                                    PrivacySettingsActivity privacySettingsActivity2 = this.d;
                                    if (i != i25) {
                                        i26 = privacySettingsActivity2.passwordRow;
                                        PrivacySettingsActivity privacySettingsActivity3 = this.d;
                                        if (i != i26) {
                                            i27 = privacySettingsActivity3.passkeysRow;
                                            PrivacySettingsActivity privacySettingsActivity4 = this.d;
                                            if (i != i27) {
                                                i28 = privacySettingsActivity4.passcodeRow;
                                                if (i != i28) {
                                                    i29 = this.d.blockedRow;
                                                    if (i == i29) {
                                                        int i33 = this.d.getMessagesController().A0;
                                                        if (i33 == 0) {
                                                            str = hi6.M0(2131753668, "BlockedEmpty");
                                                        } else if (i33 > 0) {
                                                            str = String.format(hi6.D0().y, "%d", Integer.valueOf(i33));
                                                        } else {
                                                            z9 = true;
                                                            str = str9;
                                                        }
                                                        wubVar.u(hi6.M0(2131753667, "BlockedUsers"), str, true, 2131232029, true);
                                                    }
                                                } else {
                                                    if (goa.r.length() != 0) {
                                                        M02 = hi6.M0(2131747080, null);
                                                    } else {
                                                        M02 = hi6.M0(2131747081, null);
                                                    }
                                                    wubVar.u(hi6.M0(2131747299, null), M02, true, 2131232045, true);
                                                }
                                            } else {
                                                ArrayList arrayList = privacySettingsActivity4.e;
                                                if (arrayList == null) {
                                                    z9 = true;
                                                    str2 = str9;
                                                } else if (arrayList.size() == 1 && wubVar.c.getPaint().measureText(((TL_account.Passkey) this.d.e.get(0)).name) < bm.q.x / 3.0f) {
                                                    str2 = ((TL_account.Passkey) this.d.e.get(0)).name;
                                                } else if (this.d.e.size() > 0) {
                                                    str2 = this.d.e.size() + "";
                                                } else {
                                                    str2 = hi6.M0(2131747081, null);
                                                }
                                                wubVar.u(hi6.M0(2131747293, null), str2, true, 2131232042, true);
                                            }
                                        } else {
                                            TL_account.Password password = privacySettingsActivity3.d;
                                            int i34 = 2131231769;
                                            if (password == null) {
                                                i30 = 2131231769;
                                                z9 = true;
                                                str4 = str9;
                                            } else {
                                                if (password.has_password) {
                                                    i34 = 2131231770;
                                                    str3 = hi6.M0(2131747080, null);
                                                } else {
                                                    str3 = hi6.M0(2131747081, null);
                                                }
                                                i30 = i34;
                                                str4 = str3;
                                            }
                                            wubVar.u(hi6.M0(2131743496, null), str4, true, i30, true);
                                        }
                                    } else {
                                        TL_account.Password password2 = privacySettingsActivity2.d;
                                        if (password2 == null) {
                                            z8 = true;
                                            str5 = str9;
                                        } else {
                                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(password2.login_email_pattern);
                                            int indexOf = this.d.d.login_email_pattern.indexOf(42);
                                            int lastIndexOf = this.d.d.login_email_pattern.lastIndexOf(42);
                                            if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                                ?? obj = new Object();
                                                obj.a |= 256;
                                                obj.b = indexOf;
                                                int i35 = lastIndexOf + 1;
                                                obj.c = i35;
                                                valueOf.setSpan(new wwb(obj, 0), indexOf, i35, 0);
                                            }
                                            z8 = false;
                                            str5 = valueOf;
                                        }
                                        wubVar.setPrioritizeTitleOverValue(true);
                                        String M04 = hi6.M0(2131751161, null);
                                        wubVar.y = wubVar.getDefaultImageLeft();
                                        wubVar.s = wubVar.c(false);
                                        vva vvaVar = wubVar.a;
                                        vvaVar.l(M04, false);
                                        vvaVar.i(null);
                                        vva vvaVar2 = wubVar.d;
                                        vvaVar2.setVisibility(0);
                                        vvaVar2.l(str5, false);
                                        wubVar.c.setVisibility(8);
                                        wubVar.h.setVisibility(8);
                                        gb9 gb9Var = wubVar.e;
                                        gb9Var.setVisibility(0);
                                        gb9Var.setTranslationX(0.0f);
                                        gb9Var.setTranslationY(0.0f);
                                        gb9Var.setPadding(0, bm.M(7.0f), 0, 0);
                                        gb9Var.setImageResource(2131232035);
                                        wubVar.r = true;
                                        wubVar.setWillNotDraw(false);
                                        Switch r1 = wubVar.f;
                                        if (r1 != null) {
                                            r1.setVisibility(8);
                                        }
                                        om omVar = wubVar.M;
                                        if (omVar != null) {
                                            omVar.g(null, false);
                                        }
                                        z9 = z8;
                                    }
                                } else {
                                    if (privacySettingsActivity.b0.j0() == 0) {
                                        if (this.d.getMessagesController().a == 0) {
                                            z9 = true;
                                            str6 = str9;
                                        } else {
                                            str6 = String.format(hi6.D0().y, "%d", Integer.valueOf(this.d.getMessagesController().a));
                                        }
                                    } else {
                                        str6 = String.format(hi6.D0().y, "%d", Integer.valueOf(this.d.b0.j0()));
                                    }
                                    this.d.getMessagesController().a = this.d.b0.j0();
                                    wubVar.u(hi6.M0(2131745185, null), str6, true, 2131232033, false);
                                }
                            }
                            wubVar.h(16, z9, z7);
                            return;
                        }
                        return;
                    }
                    avb avbVar = (avb) eh9Var.a;
                    i20 = this.d.secretWebpageRow;
                    if (i != i20) {
                        i21 = this.d.contactsSyncRow;
                        if (i != i21) {
                            i22 = this.d.contactsSuggestRow;
                            if (i != i22) {
                                i23 = this.d.newChatsRow;
                                if (i == i23) {
                                    avbVar.f(hi6.M0(2131754156, "ArchiveAndMute"), this.d.X, false);
                                    return;
                                }
                                return;
                            }
                            avbVar.f(hi6.M0(2131743968, "SuggestContacts"), this.d.W, false);
                            return;
                        }
                        avbVar.f(hi6.M0(2131743854, "SyncContacts"), this.d.U, true);
                        return;
                    }
                    String M05 = hi6.M0(2131745324, "SecretWebPage");
                    if (this.d.getMessagesController().B2 != 1) {
                        z10 = false;
                    }
                    avbVar.f(M05, z10, false);
                    return;
                }
                vl5 vl5Var = (vl5) eh9Var.a;
                PrivacySettingsActivity privacySettingsActivity5 = this.d;
                if (i == privacySettingsActivity5.f) {
                    vl5Var.setText(hi6.M0(2131746413, "PrivacyTitle"));
                    return;
                } else if (i == 0) {
                    vl5Var.setText(hi6.M0(2131745316, "SecurityTitle"));
                    return;
                } else if (i == privacySettingsActivity5.E) {
                    vl5Var.setText(hi6.M0(2131751477, "DeleteMyAccount"));
                    return;
                } else if (i == privacySettingsActivity5.N) {
                    vl5Var.setText(hi6.M0(2131745335, "SecretChat"));
                    return;
                } else if (i == privacySettingsActivity5.G) {
                    vl5Var.setText(hi6.M0(2131746494, "PrivacyBots"));
                    return;
                } else if (i == privacySettingsActivity5.L) {
                    vl5Var.setText(hi6.M0(2131751739, "Contacts"));
                    return;
                } else if (i == privacySettingsActivity5.x) {
                    vl5Var.setText(hi6.M0(2131747996, "NewChatsFromNonContacts"));
                    return;
                } else {
                    return;
                }
            }
            mvb mvbVar = (mvb) eh9Var.a;
            PrivacySettingsActivity privacySettingsActivity6 = this.d;
            if (i == privacySettingsActivity6.F) {
                mvbVar.setText(hi6.M0(2131751556, "DeleteAccountHelp"));
                return;
            } else if (i == privacySettingsActivity6.r) {
                mvbVar.setText(hi6.M0(2131749102, "GroupsAndChannelsHelp"));
                return;
            } else if (i == privacySettingsActivity6.w) {
                mvbVar.setText(hi6.M0(2131745186, "SessionsSettingsInfo"));
                return;
            } else if (i == privacySettingsActivity6.O) {
                mvbVar.setText(hi6.M0(2131745323, "SecretWebPageInfo"));
                return;
            } else if (i == privacySettingsActivity6.J) {
                mvbVar.setText(hi6.M0(2131746493, "PrivacyBotsInfo"));
                return;
            } else if (i == privacySettingsActivity6.h) {
                mvbVar.setText(hi6.M0(2131746460, null));
                return;
            } else if (i == privacySettingsActivity6.M) {
                mvbVar.setText(hi6.M0(2131743966, "SuggestContactsInfo"));
                return;
            } else if (i == privacySettingsActivity6.y) {
                mvbVar.setText(hi6.M0(2131754155, "ArchiveAndMuteInfo"));
                return;
            } else {
                return;
            }
        }
        if (eh9Var.a.getTag() != null && ((Integer) eh9Var.a.getTag()).intValue() == i) {
            z = true;
        } else {
            z = false;
        }
        eh9Var.a.setTag(Integer.valueOf(i));
        uwb uwbVar = (uwb) eh9Var.a;
        uwbVar.setBetterLayout(true);
        i2 = this.d.webSessionsRow;
        if (i != i2) {
            i3 = this.d.phoneNumberRow;
            PrivacySettingsActivity privacySettingsActivity7 = this.d;
            if (i != i3) {
                i4 = privacySettingsActivity7.lastSeenRow;
                PrivacySettingsActivity privacySettingsActivity8 = this.d;
                if (i == i4) {
                    if (privacySettingsActivity8.getContactsController().t(0)) {
                        z6 = true;
                        b = 30;
                    } else {
                        str8 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 0);
                        z6 = false;
                    }
                    uwbVar.c(hi6.M0(2131746459, "PrivacyLastSeen"), str8, false, true);
                } else {
                    if (i != privacySettingsActivity8.n) {
                        i5 = privacySettingsActivity8.callsRow;
                        PrivacySettingsActivity privacySettingsActivity9 = this.d;
                        if (i != i5) {
                            i6 = privacySettingsActivity9.profilePhotoRow;
                            PrivacySettingsActivity privacySettingsActivity10 = this.d;
                            if (i != i6) {
                                i7 = privacySettingsActivity10.bioRow;
                                PrivacySettingsActivity privacySettingsActivity11 = this.d;
                                if (i != i7) {
                                    i8 = privacySettingsActivity11.musicRow;
                                    PrivacySettingsActivity privacySettingsActivity12 = this.d;
                                    if (i != i8) {
                                        i9 = privacySettingsActivity12.birthdayRow;
                                        PrivacySettingsActivity privacySettingsActivity13 = this.d;
                                        if (i != i9) {
                                            i10 = privacySettingsActivity13.giftsRow;
                                            PrivacySettingsActivity privacySettingsActivity14 = this.d;
                                            if (i != i10) {
                                                i11 = privacySettingsActivity14.forwardsRow;
                                                PrivacySettingsActivity privacySettingsActivity15 = this.d;
                                                if (i != i11) {
                                                    i12 = privacySettingsActivity15.voicesRow;
                                                    PrivacySettingsActivity privacySettingsActivity16 = this.d;
                                                    int i36 = 2131747395;
                                                    if (i != i12) {
                                                        i13 = privacySettingsActivity16.noncontactsRow;
                                                        PrivacySettingsActivity privacySettingsActivity17 = this.d;
                                                        if (i == i13) {
                                                            if (privacySettingsActivity17.Z) {
                                                                i36 = 2131751738;
                                                            } else if (privacySettingsActivity17.Y) {
                                                                i36 = 2131751737;
                                                            }
                                                            String M06 = hi6.M0(i36, null);
                                                            if (this.d.getMessagesController().n4.w2.f && !this.d.getMessagesController().n4.T1.f) {
                                                                A0 = hi6.M0(2131746454, null);
                                                            } else {
                                                                A0 = this.d.A0(hi6.M0(2131746454, null));
                                                            }
                                                            i18 = this.d.musicRow;
                                                            if (i18 != -1) {
                                                                z3 = true;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            uwbVar.c(A0, M06, false, z3);
                                                        } else if (i != privacySettingsActivity17.H) {
                                                            i14 = privacySettingsActivity17.deleteAccountRow;
                                                            PrivacySettingsActivity privacySettingsActivity18 = this.d;
                                                            if (i != i14) {
                                                                i15 = privacySettingsActivity18.paymentsClearRow;
                                                                if (i == i15) {
                                                                    uwbVar.b(hi6.M0(2131746441, "PrivacyPaymentsClear"), true);
                                                                } else {
                                                                    PrivacySettingsActivity privacySettingsActivity19 = this.d;
                                                                    if (i != privacySettingsActivity19.I) {
                                                                        i16 = privacySettingsActivity19.secretMapRow;
                                                                        if (i != i16) {
                                                                            i17 = this.d.contactsDeleteRow;
                                                                            if (i == i17) {
                                                                                uwbVar.b(hi6.M0(2131743852, "SyncContactsDelete"), true);
                                                                            }
                                                                        } else {
                                                                            int i37 = goa.k0;
                                                                            if (i37 != 0) {
                                                                                if (i37 != 1) {
                                                                                    if (i37 != 2) {
                                                                                        M0 = hi6.M0(2131748402, "MapPreviewProviderYandex");
                                                                                    } else {
                                                                                        M0 = hi6.M0(2131748405, "MapPreviewProviderNobody");
                                                                                    }
                                                                                } else {
                                                                                    M0 = hi6.M0(2131748406, "MapPreviewProviderGoogle");
                                                                                }
                                                                            } else {
                                                                                M0 = hi6.M0(2131748404, "MapPreviewProviderTelegram");
                                                                            }
                                                                            uwbVar.c(hi6.M0(2131748407, "MapPreviewProvider"), M0, this.d.S, true);
                                                                            this.d.S = false;
                                                                        }
                                                                    } else {
                                                                        uwbVar.b(hi6.M0(2131746506, null), true);
                                                                    }
                                                                }
                                                            } else {
                                                                if (privacySettingsActivity18.getContactsController().H != 2) {
                                                                    z2 = true;
                                                                } else {
                                                                    int i38 = this.d.getContactsController().I;
                                                                    if (i38 <= 182) {
                                                                        str8 = hi6.G(i38 / 30, "Months", new Object[0]);
                                                                    } else if (i38 == 365) {
                                                                        str8 = hi6.G(12, "Months", new Object[0]);
                                                                    } else if (i38 == 548) {
                                                                        str8 = hi6.G(18, "Months", new Object[0]);
                                                                    } else if (i38 == 730) {
                                                                        str8 = hi6.G(24, "Months", new Object[0]);
                                                                    } else if (i38 > 30) {
                                                                        str8 = hi6.G((int) Math.round(i38 / 30.0d), "Months", new Object[0]);
                                                                    } else {
                                                                        str8 = hi6.G(i38, "Days", new Object[0]);
                                                                    }
                                                                    z2 = false;
                                                                }
                                                                uwbVar.c(hi6.M0(2131751554, "DeleteAccountIfAwayFor3"), str8, this.d.R, false);
                                                                this.d.R = false;
                                                            }
                                                        } else {
                                                            uwbVar.b(hi6.M0(2131743793, "TelegramPassport"), true);
                                                        }
                                                    } else {
                                                        if (privacySettingsActivity16.getContactsController().t(8)) {
                                                            B0 = null;
                                                            z4 = true;
                                                            b = 30;
                                                        } else {
                                                            if (!this.d.getUserConfig().p()) {
                                                                B0 = hi6.M0(2131747395, null);
                                                            } else {
                                                                B0 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 8);
                                                            }
                                                            z4 = false;
                                                        }
                                                        SpannableStringBuilder A02 = this.d.A0(hi6.M0(2131746402, null));
                                                        i19 = this.d.noncontactsRow;
                                                        if (i19 != -1) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = false;
                                                        }
                                                        uwbVar.c(A02, B0, false, z5);
                                                        ezb.s(uwbVar.getValueImageView(), cyb.g6, null, PorterDuff.Mode.MULTIPLY);
                                                        z9 = z4;
                                                    }
                                                } else {
                                                    if (privacySettingsActivity15.getContactsController().t(5)) {
                                                        z6 = true;
                                                        b = 30;
                                                    } else {
                                                        str8 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 5);
                                                        z6 = false;
                                                    }
                                                    uwbVar.c(hi6.M0(2131746481, "PrivacyForwards"), str8, false, true);
                                                }
                                            } else {
                                                if (privacySettingsActivity14.getContactsController().t(12)) {
                                                    B02 = null;
                                                    z2 = true;
                                                    b = 30;
                                                } else {
                                                    B02 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 12);
                                                    z2 = false;
                                                }
                                                uwbVar.c(hi6.M0(2131746473, null), B02, false, true);
                                            }
                                        } else {
                                            if (privacySettingsActivity13.getContactsController().t(11)) {
                                                B03 = null;
                                                z2 = true;
                                                b = 30;
                                            } else {
                                                B03 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 11);
                                                z2 = false;
                                            }
                                            uwbVar.c(hi6.M0(2131746504, null), B03, false, true);
                                        }
                                    } else {
                                        if (privacySettingsActivity12.getContactsController().t(14)) {
                                            B04 = null;
                                            z2 = true;
                                            b = 30;
                                        } else {
                                            B04 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 14);
                                            z2 = false;
                                        }
                                        uwbVar.c(hi6.M0(2131746448, null), B04, false, true);
                                    }
                                } else {
                                    if (privacySettingsActivity11.getContactsController().t(9)) {
                                        z6 = true;
                                        b = 30;
                                    } else {
                                        str8 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 9);
                                        z6 = false;
                                    }
                                    uwbVar.c(hi6.M0(2131746511, "PrivacyBio"), str8, false, true);
                                }
                            } else {
                                if (privacySettingsActivity10.getContactsController().t(4)) {
                                    z6 = true;
                                    b = 30;
                                } else {
                                    str8 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 4);
                                    z6 = false;
                                }
                                uwbVar.c(hi6.M0(2131746421, "PrivacyProfilePhoto"), str8, false, true);
                            }
                        } else {
                            if (privacySettingsActivity9.getContactsController().t(2)) {
                                z6 = true;
                                b = 30;
                            } else {
                                str8 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 2);
                                z6 = false;
                            }
                            uwbVar.c(hi6.M0(2131752571, "Calls"), str8, false, true);
                        }
                    } else {
                        if (privacySettingsActivity8.getContactsController().t(1)) {
                            B05 = null;
                            z2 = true;
                            b = 30;
                        } else {
                            B05 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 1);
                            z2 = false;
                        }
                        uwbVar.c(hi6.M0(2131746461, null), B05, false, false);
                    }
                    z9 = z2;
                }
            } else {
                if (privacySettingsActivity7.getContactsController().t(6)) {
                    z6 = true;
                    b = 30;
                } else {
                    str8 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 6);
                    z6 = false;
                }
                uwbVar.c(hi6.M0(2131746434, "PrivacyPhone"), str8, false, true);
            }
            z9 = z6;
        } else {
            uwbVar.b(hi6.M0(2131742368, "WebSessionsTitle"), false);
        }
        uwbVar.r = z9;
        uwbVar.E = b;
        if (!z) {
            if (z9) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            uwbVar.y = f;
        } else {
            uwbVar.F = true;
        }
        uwbVar.invalidate();
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View uwbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            uwbVar = new avb(context);
                        } else {
                            uwbVar = new wub(context);
                        }
                    } else {
                        uwbVar = new zla(context, (ps9) null);
                    }
                } else {
                    uwbVar = new vl5(context);
                }
            } else {
                uwbVar = new mvb(context);
            }
        } else {
            uwbVar = new uwb(context);
        }
        return new eh9(uwbVar);
    }
}
