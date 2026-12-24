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
public final class fy8 extends ai9 {
    public final Context c;
    public final PrivacySettingsActivity d;

    public fy8(PrivacySettingsActivity privacySettingsActivity, Context context) {
        this.d = privacySettingsActivity;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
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
        int b = cj9Var.b();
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
    public final void t(cj9 cj9Var, int i) {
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
        int i31 = cj9Var.f;
        byte b = 16;
        String str8 = null;
        boolean z9 = false;
        boolean z10 = true;
        if (i31 != 0) {
            if (i31 != 1) {
                if (i31 != 2) {
                    if (i31 != 3) {
                        if (i31 == 5) {
                            View view = cj9Var.a;
                            gxb gxbVar = (gxb) view;
                            if (view.getTag() != null && ((Integer) cj9Var.a.getTag()).intValue() == i) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            cj9Var.a.setTag(Integer.valueOf(i));
                            gxbVar.setPrioritizeTitleOverValue(false);
                            i24 = this.d.autoDeleteMesages;
                            PrivacySettingsActivity privacySettingsActivity = this.d;
                            if (i == i24) {
                                int i32 = privacySettingsActivity.getUserConfig().q0;
                                if (i32 == -1) {
                                    str7 = null;
                                    z9 = true;
                                } else {
                                    if (i32 > 0) {
                                        M03 = wi6.c0(i32 * 60);
                                    } else {
                                        M03 = wi6.M0(2131747032, "PasswordOff");
                                    }
                                    str7 = M03;
                                }
                                gxbVar.u(wi6.M0(2131753836, "AutoDeleteMessages"), str7, true, 2131232031, true);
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
                                                            str = wi6.M0(2131753668, "BlockedEmpty");
                                                        } else if (i33 > 0) {
                                                            str = String.format(wi6.D0().y, "%d", Integer.valueOf(i33));
                                                        } else {
                                                            z9 = true;
                                                            str = str9;
                                                        }
                                                        gxbVar.u(wi6.M0(2131753667, "BlockedUsers"), str, true, 2131232033, true);
                                                    }
                                                } else {
                                                    if (hqa.q.length() != 0) {
                                                        M02 = wi6.M0(2131747031, null);
                                                    } else {
                                                        M02 = wi6.M0(2131747032, null);
                                                    }
                                                    gxbVar.u(wi6.M0(2131747250, null), M02, true, 2131232049, true);
                                                }
                                            } else {
                                                ArrayList arrayList = privacySettingsActivity4.e;
                                                if (arrayList == null) {
                                                    z9 = true;
                                                    str2 = str9;
                                                } else if (arrayList.size() == 1 && gxbVar.c.getPaint().measureText(((TL_account.Passkey) this.d.e.get(0)).name) < bm.q.x / 3.0f) {
                                                    str2 = ((TL_account.Passkey) this.d.e.get(0)).name;
                                                } else if (this.d.e.size() > 0) {
                                                    str2 = this.d.e.size() + "";
                                                } else {
                                                    str2 = wi6.M0(2131747032, null);
                                                }
                                                gxbVar.u(wi6.M0(2131747244, null), str2, true, 2131232046, true);
                                            }
                                        } else {
                                            TL_account.Password password = privacySettingsActivity3.d;
                                            int i34 = 2131231773;
                                            if (password == null) {
                                                i30 = 2131231773;
                                                z9 = true;
                                                str4 = str9;
                                            } else {
                                                if (password.has_password) {
                                                    i34 = 2131231774;
                                                    str3 = wi6.M0(2131747031, null);
                                                } else {
                                                    str3 = wi6.M0(2131747032, null);
                                                }
                                                i30 = i34;
                                                str4 = str3;
                                            }
                                            gxbVar.u(wi6.M0(2131743415, null), str4, true, i30, true);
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
                                                valueOf.setSpan(new hzb(obj, 0), indexOf, i35, 0);
                                            }
                                            z8 = false;
                                            str5 = valueOf;
                                        }
                                        gxbVar.setPrioritizeTitleOverValue(true);
                                        String M04 = wi6.M0(2131751158, null);
                                        gxbVar.y = gxbVar.getDefaultImageLeft();
                                        gxbVar.s = gxbVar.c(false);
                                        xxa xxaVar = gxbVar.a;
                                        xxaVar.l(M04, false);
                                        xxaVar.i(null);
                                        xxa xxaVar2 = gxbVar.d;
                                        xxaVar2.setVisibility(0);
                                        xxaVar2.l(str5, false);
                                        gxbVar.c.setVisibility(8);
                                        gxbVar.h.setVisibility(8);
                                        fd9 fd9Var = gxbVar.e;
                                        fd9Var.setVisibility(0);
                                        fd9Var.setTranslationX(0.0f);
                                        fd9Var.setTranslationY(0.0f);
                                        fd9Var.setPadding(0, bm.M(7.0f), 0, 0);
                                        fd9Var.setImageResource(2131232039);
                                        gxbVar.r = true;
                                        gxbVar.setWillNotDraw(false);
                                        Switch r1 = gxbVar.f;
                                        if (r1 != null) {
                                            r1.setVisibility(8);
                                        }
                                        om omVar = gxbVar.M;
                                        if (omVar != null) {
                                            omVar.g(null, false);
                                        }
                                        z9 = z8;
                                    }
                                } else {
                                    if (privacySettingsActivity.b0.i0() == 0) {
                                        if (this.d.getMessagesController().a == 0) {
                                            z9 = true;
                                            str6 = str9;
                                        } else {
                                            str6 = String.format(wi6.D0().y, "%d", Integer.valueOf(this.d.getMessagesController().a));
                                        }
                                    } else {
                                        str6 = String.format(wi6.D0().y, "%d", Integer.valueOf(this.d.b0.i0()));
                                    }
                                    this.d.getMessagesController().a = this.d.b0.i0();
                                    gxbVar.u(wi6.M0(2131745135, null), str6, true, 2131232037, false);
                                }
                            }
                            gxbVar.h(16, z9, z7);
                            return;
                        }
                        return;
                    }
                    kxb kxbVar = (kxb) cj9Var.a;
                    i20 = this.d.secretWebpageRow;
                    if (i != i20) {
                        i21 = this.d.contactsSyncRow;
                        if (i != i21) {
                            i22 = this.d.contactsSuggestRow;
                            if (i != i22) {
                                i23 = this.d.newChatsRow;
                                if (i == i23) {
                                    kxbVar.f(wi6.M0(2131754156, "ArchiveAndMute"), this.d.X, false);
                                    return;
                                }
                                return;
                            }
                            kxbVar.f(wi6.M0(2131743889, "SuggestContacts"), this.d.W, false);
                            return;
                        }
                        kxbVar.f(wi6.M0(2131743775, "SyncContacts"), this.d.U, true);
                        return;
                    }
                    String M05 = wi6.M0(2131745274, "SecretWebPage");
                    if (this.d.getMessagesController().B2 != 1) {
                        z10 = false;
                    }
                    kxbVar.f(M05, z10, false);
                    return;
                }
                jm5 jm5Var = (jm5) cj9Var.a;
                PrivacySettingsActivity privacySettingsActivity5 = this.d;
                if (i == privacySettingsActivity5.f) {
                    jm5Var.setText(wi6.M0(2131746363, "PrivacyTitle"));
                    return;
                } else if (i == 0) {
                    jm5Var.setText(wi6.M0(2131745266, "SecurityTitle"));
                    return;
                } else if (i == privacySettingsActivity5.E) {
                    jm5Var.setText(wi6.M0(2131751474, "DeleteMyAccount"));
                    return;
                } else if (i == privacySettingsActivity5.N) {
                    jm5Var.setText(wi6.M0(2131745285, "SecretChat"));
                    return;
                } else if (i == privacySettingsActivity5.G) {
                    jm5Var.setText(wi6.M0(2131746444, "PrivacyBots"));
                    return;
                } else if (i == privacySettingsActivity5.L) {
                    jm5Var.setText(wi6.M0(2131751736, "Contacts"));
                    return;
                } else if (i == privacySettingsActivity5.x) {
                    jm5Var.setText(wi6.M0(2131747947, "NewChatsFromNonContacts"));
                    return;
                } else {
                    return;
                }
            }
            wxb wxbVar = (wxb) cj9Var.a;
            PrivacySettingsActivity privacySettingsActivity6 = this.d;
            if (i == privacySettingsActivity6.F) {
                wxbVar.setText(wi6.M0(2131751553, "DeleteAccountHelp"));
                return;
            } else if (i == privacySettingsActivity6.r) {
                wxbVar.setText(wi6.M0(2131749053, "GroupsAndChannelsHelp"));
                return;
            } else if (i == privacySettingsActivity6.w) {
                wxbVar.setText(wi6.M0(2131745136, "SessionsSettingsInfo"));
                return;
            } else if (i == privacySettingsActivity6.O) {
                wxbVar.setText(wi6.M0(2131745273, "SecretWebPageInfo"));
                return;
            } else if (i == privacySettingsActivity6.J) {
                wxbVar.setText(wi6.M0(2131746443, "PrivacyBotsInfo"));
                return;
            } else if (i == privacySettingsActivity6.h) {
                wxbVar.setText(wi6.M0(2131746410, null));
                return;
            } else if (i == privacySettingsActivity6.M) {
                wxbVar.setText(wi6.M0(2131743887, "SuggestContactsInfo"));
                return;
            } else if (i == privacySettingsActivity6.y) {
                wxbVar.setText(wi6.M0(2131754155, "ArchiveAndMuteInfo"));
                return;
            } else {
                return;
            }
        }
        if (cj9Var.a.getTag() != null && ((Integer) cj9Var.a.getTag()).intValue() == i) {
            z = true;
        } else {
            z = false;
        }
        cj9Var.a.setTag(Integer.valueOf(i));
        fzb fzbVar = (fzb) cj9Var.a;
        fzbVar.setBetterLayout(true);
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
                    fzbVar.c(wi6.M0(2131746409, "PrivacyLastSeen"), str8, false, true);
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
                                                    int i36 = 2131747346;
                                                    if (i != i12) {
                                                        i13 = privacySettingsActivity16.noncontactsRow;
                                                        PrivacySettingsActivity privacySettingsActivity17 = this.d;
                                                        if (i == i13) {
                                                            if (privacySettingsActivity17.Z) {
                                                                i36 = 2131751735;
                                                            } else if (privacySettingsActivity17.Y) {
                                                                i36 = 2131751734;
                                                            }
                                                            String M06 = wi6.M0(i36, null);
                                                            if (this.d.getMessagesController().n4.C2.f && !this.d.getMessagesController().n4.Z1.f) {
                                                                A0 = wi6.M0(2131746404, null);
                                                            } else {
                                                                A0 = this.d.A0(wi6.M0(2131746404, null));
                                                            }
                                                            i18 = this.d.musicRow;
                                                            if (i18 != -1) {
                                                                z3 = true;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            fzbVar.c(A0, M06, false, z3);
                                                        } else if (i != privacySettingsActivity17.H) {
                                                            i14 = privacySettingsActivity17.deleteAccountRow;
                                                            PrivacySettingsActivity privacySettingsActivity18 = this.d;
                                                            if (i != i14) {
                                                                i15 = privacySettingsActivity18.paymentsClearRow;
                                                                if (i == i15) {
                                                                    fzbVar.b(wi6.M0(2131746391, "PrivacyPaymentsClear"), true);
                                                                } else {
                                                                    PrivacySettingsActivity privacySettingsActivity19 = this.d;
                                                                    if (i != privacySettingsActivity19.I) {
                                                                        i16 = privacySettingsActivity19.secretMapRow;
                                                                        if (i != i16) {
                                                                            i17 = this.d.contactsDeleteRow;
                                                                            if (i == i17) {
                                                                                fzbVar.b(wi6.M0(2131743773, "SyncContactsDelete"), true);
                                                                            }
                                                                        } else {
                                                                            int i37 = hqa.j0;
                                                                            if (i37 != 0) {
                                                                                if (i37 != 1) {
                                                                                    if (i37 != 2) {
                                                                                        M0 = wi6.M0(2131748353, "MapPreviewProviderYandex");
                                                                                    } else {
                                                                                        M0 = wi6.M0(2131748356, "MapPreviewProviderNobody");
                                                                                    }
                                                                                } else {
                                                                                    M0 = wi6.M0(2131748357, "MapPreviewProviderGoogle");
                                                                                }
                                                                            } else {
                                                                                M0 = wi6.M0(2131748355, "MapPreviewProviderTelegram");
                                                                            }
                                                                            fzbVar.c(wi6.M0(2131748358, "MapPreviewProvider"), M0, this.d.S, true);
                                                                            this.d.S = false;
                                                                        }
                                                                    } else {
                                                                        fzbVar.b(wi6.M0(2131746456, null), true);
                                                                    }
                                                                }
                                                            } else {
                                                                if (privacySettingsActivity18.getContactsController().H != 2) {
                                                                    z2 = true;
                                                                } else {
                                                                    int i38 = this.d.getContactsController().I;
                                                                    if (i38 <= 182) {
                                                                        str8 = wi6.G(i38 / 30, "Months", new Object[0]);
                                                                    } else if (i38 == 365) {
                                                                        str8 = wi6.G(12, "Months", new Object[0]);
                                                                    } else if (i38 == 548) {
                                                                        str8 = wi6.G(18, "Months", new Object[0]);
                                                                    } else if (i38 == 730) {
                                                                        str8 = wi6.G(24, "Months", new Object[0]);
                                                                    } else if (i38 > 30) {
                                                                        str8 = wi6.G((int) Math.round(i38 / 30.0d), "Months", new Object[0]);
                                                                    } else {
                                                                        str8 = wi6.G(i38, "Days", new Object[0]);
                                                                    }
                                                                    z2 = false;
                                                                }
                                                                fzbVar.c(wi6.M0(2131751551, "DeleteAccountIfAwayFor3"), str8, this.d.R, false);
                                                                this.d.R = false;
                                                            }
                                                        } else {
                                                            fzbVar.b(wi6.M0(2131743714, "TelegramPassport"), true);
                                                        }
                                                    } else {
                                                        if (privacySettingsActivity16.getContactsController().t(8)) {
                                                            B0 = null;
                                                            z4 = true;
                                                            b = 30;
                                                        } else {
                                                            if (!this.d.getUserConfig().p()) {
                                                                B0 = wi6.M0(2131747346, null);
                                                            } else {
                                                                B0 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 8);
                                                            }
                                                            z4 = false;
                                                        }
                                                        SpannableStringBuilder A02 = this.d.A0(wi6.M0(2131746352, null));
                                                        i19 = this.d.noncontactsRow;
                                                        if (i19 != -1) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = false;
                                                        }
                                                        fzbVar.c(A02, B0, false, z5);
                                                        r1c.s(fzbVar.getValueImageView(), p0c.g6, null, PorterDuff.Mode.MULTIPLY);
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
                                                    fzbVar.c(wi6.M0(2131746431, "PrivacyForwards"), str8, false, true);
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
                                                fzbVar.c(wi6.M0(2131746423, null), B02, false, true);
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
                                            fzbVar.c(wi6.M0(2131746454, null), B03, false, true);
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
                                        fzbVar.c(wi6.M0(2131746398, null), B04, false, true);
                                    }
                                } else {
                                    if (privacySettingsActivity11.getContactsController().t(9)) {
                                        z6 = true;
                                        b = 30;
                                    } else {
                                        str8 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 9);
                                        z6 = false;
                                    }
                                    fzbVar.c(wi6.M0(2131746461, "PrivacyBio"), str8, false, true);
                                }
                            } else {
                                if (privacySettingsActivity10.getContactsController().t(4)) {
                                    z6 = true;
                                    b = 30;
                                } else {
                                    str8 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 4);
                                    z6 = false;
                                }
                                fzbVar.c(wi6.M0(2131746371, "PrivacyProfilePhoto"), str8, false, true);
                            }
                        } else {
                            if (privacySettingsActivity9.getContactsController().t(2)) {
                                z6 = true;
                                b = 30;
                            } else {
                                str8 = PrivacySettingsActivity.B0(this.d.getAccountInstance(), 2);
                                z6 = false;
                            }
                            fzbVar.c(wi6.M0(2131752571, "Calls"), str8, false, true);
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
                        fzbVar.c(wi6.M0(2131746411, null), B05, false, false);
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
                fzbVar.c(wi6.M0(2131746384, "PrivacyPhone"), str8, false, true);
            }
            z9 = z6;
        } else {
            fzbVar.b(wi6.M0(2131742285, "WebSessionsTitle"), false);
        }
        fzbVar.r = z9;
        fzbVar.E = b;
        if (!z) {
            if (z9) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            fzbVar.y = f;
        } else {
            fzbVar.F = true;
        }
        fzbVar.invalidate();
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View fzbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            fzbVar = new kxb(context);
                        } else {
                            fzbVar = new gxb(context);
                        }
                    } else {
                        fzbVar = new aoa(context, (nu9) null);
                    }
                } else {
                    fzbVar = new jm5(context);
                }
            } else {
                fzbVar = new wxb(context);
            }
        } else {
            fzbVar = new fzb(context);
        }
        return new cj9(fzbVar);
    }
}
