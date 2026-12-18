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
public final class i39 extends an9 {
    public final Context c;
    public final PrivacySettingsActivity d;

    public i39(PrivacySettingsActivity privacySettingsActivity, Context context) {
        this.d = privacySettingsActivity;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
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
        int b = co9Var.b();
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
                                                                            if (b != i18 || privacySettingsActivity.getContactsController().K != 2) {
                                                                                i19 = privacySettingsActivity.newChatsRow;
                                                                                if (b != i19 || privacySettingsActivity.getContactsController().J != 2) {
                                                                                    i20 = privacySettingsActivity.emailLoginRow;
                                                                                    if (b != i20) {
                                                                                        i21 = privacySettingsActivity.paymentsClearRow;
                                                                                        if (b != i21) {
                                                                                            i22 = privacySettingsActivity.secretMapRow;
                                                                                            if (b != i22) {
                                                                                                i23 = privacySettingsActivity.contactsSyncRow;
                                                                                                if (b != i23 && b != privacySettingsActivity.K) {
                                                                                                    i24 = privacySettingsActivity.contactsDeleteRow;
                                                                                                    if (b != i24) {
                                                                                                        i25 = privacySettingsActivity.contactsSuggestRow;
                                                                                                        if (b != i25) {
                                                                                                            i26 = privacySettingsActivity.autoDeleteMesages;
                                                                                                            if (b != i26 && b != privacySettingsActivity.L) {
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
        return this.d.S;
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
        if (i != privacySettingsActivity.K) {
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
                                    if (i != i8 && i != privacySettingsActivity.L) {
                                        if (i != privacySettingsActivity.h && i != privacySettingsActivity.I && i != privacySettingsActivity.r && i != privacySettingsActivity.w && i != privacySettingsActivity.R && i != privacySettingsActivity.M && i != privacySettingsActivity.P && i != privacySettingsActivity.y) {
                                            if (i != 0 && i != privacySettingsActivity.H && i != privacySettingsActivity.f && i != privacySettingsActivity.Q && i != privacySettingsActivity.J && i != privacySettingsActivity.O && i != privacySettingsActivity.x) {
                                                i9 = privacySettingsActivity.secretWebpageRow;
                                                if (i != i9) {
                                                    i10 = privacySettingsActivity.contactsSyncRow;
                                                    if (i != i10) {
                                                        i11 = privacySettingsActivity.contactsSuggestRow;
                                                        if (i != i11) {
                                                            i12 = privacySettingsActivity.newChatsRow;
                                                            if (i != i12) {
                                                                if (i != privacySettingsActivity.N) {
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
    public final void t(co9 co9Var, int i) {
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
        CharSequence H0;
        int i18;
        boolean z3;
        CharSequence I0;
        boolean z4;
        int i19;
        boolean z5;
        boolean z6;
        String I02;
        String I03;
        String I04;
        String I05;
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
        int i31 = co9Var.f;
        byte b = 16;
        String str8 = null;
        boolean z9 = false;
        boolean z10 = true;
        if (i31 != 0) {
            if (i31 != 1) {
                if (i31 != 2) {
                    if (i31 != 3) {
                        if (i31 == 5) {
                            View view = co9Var.a;
                            b3c b3cVar = (b3c) view;
                            if (view.getTag() != null && ((Integer) co9Var.a.getTag()).intValue() == i) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            co9Var.a.setTag(Integer.valueOf(i));
                            b3cVar.setPrioritizeTitleOverValue(false);
                            i24 = this.d.autoDeleteMesages;
                            PrivacySettingsActivity privacySettingsActivity = this.d;
                            if (i == i24) {
                                int i32 = privacySettingsActivity.getUserConfig().t0;
                                if (i32 == -1) {
                                    str7 = null;
                                    z9 = true;
                                } else {
                                    if (i32 > 0) {
                                        M03 = on6.c0(i32 * 60);
                                    } else {
                                        M03 = on6.M0(2131747045, "PasswordOff");
                                    }
                                    str7 = M03;
                                }
                                b3cVar.u(on6.M0(2131753836, "AutoDeleteMessages"), str7, true, 2131232031, true);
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
                                                        int i33 = this.d.getMessagesController().D0;
                                                        if (i33 == 0) {
                                                            str = on6.M0(2131753668, "BlockedEmpty");
                                                        } else if (i33 > 0) {
                                                            str = String.format(on6.D0().y, "%d", Integer.valueOf(i33));
                                                        } else {
                                                            z9 = true;
                                                            str = str9;
                                                        }
                                                        b3cVar.u(on6.M0(2131753667, "BlockedUsers"), str, true, 2131232033, true);
                                                    }
                                                } else {
                                                    if (hwa.r.length() != 0) {
                                                        M02 = on6.M0(2131747044, null);
                                                    } else {
                                                        M02 = on6.M0(2131747045, null);
                                                    }
                                                    b3cVar.u(on6.M0(2131747263, null), M02, true, 2131232049, true);
                                                }
                                            } else {
                                                ArrayList arrayList = privacySettingsActivity4.e;
                                                if (arrayList == null) {
                                                    z9 = true;
                                                    str2 = str9;
                                                } else if (arrayList.size() == 1 && b3cVar.c.getPaint().measureText(((TL_account.Passkey) this.d.e.get(0)).name) < cm.q.x / 3.0f) {
                                                    str2 = ((TL_account.Passkey) this.d.e.get(0)).name;
                                                } else if (this.d.e.size() > 0) {
                                                    str2 = this.d.e.size() + "";
                                                } else {
                                                    str2 = on6.M0(2131747045, null);
                                                }
                                                b3cVar.u(on6.M0(2131747257, null), str2, true, 2131232046, true);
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
                                                    str3 = on6.M0(2131747044, null);
                                                } else {
                                                    str3 = on6.M0(2131747045, null);
                                                }
                                                i30 = i34;
                                                str4 = str3;
                                            }
                                            b3cVar.u(on6.M0(2131743460, null), str4, true, i30, true);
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
                                                valueOf.setSpan(new b5c(obj, 0), indexOf, i35, 0);
                                            }
                                            z8 = false;
                                            str5 = valueOf;
                                        }
                                        b3cVar.setPrioritizeTitleOverValue(true);
                                        String M04 = on6.M0(2131751161, null);
                                        b3cVar.y = b3cVar.getDefaultImageLeft();
                                        b3cVar.s = b3cVar.c(false);
                                        t3b t3bVar = b3cVar.a;
                                        t3bVar.l(M04, false);
                                        t3bVar.i(null);
                                        t3b t3bVar2 = b3cVar.d;
                                        t3bVar2.setVisibility(0);
                                        t3bVar2.l(str5, false);
                                        b3cVar.c.setVisibility(8);
                                        b3cVar.h.setVisibility(8);
                                        ei9 ei9Var = b3cVar.e;
                                        ei9Var.setVisibility(0);
                                        ei9Var.setTranslationX(0.0f);
                                        ei9Var.setTranslationY(0.0f);
                                        ei9Var.setPadding(0, cm.M(7.0f), 0, 0);
                                        ei9Var.setImageResource(2131232039);
                                        b3cVar.r = true;
                                        b3cVar.setWillNotDraw(false);
                                        Switch r1 = b3cVar.f;
                                        if (r1 != null) {
                                            r1.setVisibility(8);
                                        }
                                        pm pmVar = b3cVar.P;
                                        if (pmVar != null) {
                                            pmVar.g(null, false);
                                        }
                                        z9 = z8;
                                    }
                                } else {
                                    if (privacySettingsActivity.e0.p0() == 0) {
                                        if (this.d.getMessagesController().a == 0) {
                                            z9 = true;
                                            str6 = str9;
                                        } else {
                                            str6 = String.format(on6.D0().y, "%d", Integer.valueOf(this.d.getMessagesController().a));
                                        }
                                    } else {
                                        str6 = String.format(on6.D0().y, "%d", Integer.valueOf(this.d.e0.p0()));
                                    }
                                    this.d.getMessagesController().a = this.d.e0.p0();
                                    b3cVar.u(on6.M0(2131745149, null), str6, true, 2131232037, false);
                                }
                            }
                            b3cVar.h(16, z9, z7);
                            return;
                        }
                        return;
                    }
                    f3c f3cVar = (f3c) co9Var.a;
                    i20 = this.d.secretWebpageRow;
                    if (i != i20) {
                        i21 = this.d.contactsSyncRow;
                        if (i != i21) {
                            i22 = this.d.contactsSuggestRow;
                            if (i != i22) {
                                i23 = this.d.newChatsRow;
                                if (i == i23) {
                                    f3cVar.f(on6.M0(2131754156, "ArchiveAndMute"), this.d.a0, false);
                                    return;
                                }
                                return;
                            }
                            f3cVar.f(on6.M0(2131743932, "SuggestContacts"), this.d.Z, false);
                            return;
                        }
                        f3cVar.f(on6.M0(2131743818, "SyncContacts"), this.d.X, true);
                        return;
                    }
                    String M05 = on6.M0(2131745288, "SecretWebPage");
                    if (this.d.getMessagesController().E2 != 1) {
                        z10 = false;
                    }
                    f3cVar.f(M05, z10, false);
                    return;
                }
                qq5 qq5Var = (qq5) co9Var.a;
                PrivacySettingsActivity privacySettingsActivity5 = this.d;
                if (i == privacySettingsActivity5.f) {
                    qq5Var.setText(on6.M0(2131746377, "PrivacyTitle"));
                    return;
                } else if (i == 0) {
                    qq5Var.setText(on6.M0(2131745280, "SecurityTitle"));
                    return;
                } else if (i == privacySettingsActivity5.H) {
                    qq5Var.setText(on6.M0(2131751477, "DeleteMyAccount"));
                    return;
                } else if (i == privacySettingsActivity5.Q) {
                    qq5Var.setText(on6.M0(2131745299, "SecretChat"));
                    return;
                } else if (i == privacySettingsActivity5.J) {
                    qq5Var.setText(on6.M0(2131746458, "PrivacyBots"));
                    return;
                } else if (i == privacySettingsActivity5.O) {
                    qq5Var.setText(on6.M0(2131751739, "Contacts"));
                    return;
                } else if (i == privacySettingsActivity5.x) {
                    qq5Var.setText(on6.M0(2131747960, "NewChatsFromNonContacts"));
                    return;
                } else {
                    return;
                }
            }
            r3c r3cVar = (r3c) co9Var.a;
            PrivacySettingsActivity privacySettingsActivity6 = this.d;
            if (i == privacySettingsActivity6.I) {
                r3cVar.setText(on6.M0(2131751556, "DeleteAccountHelp"));
                return;
            } else if (i == privacySettingsActivity6.r) {
                r3cVar.setText(on6.M0(2131749066, "GroupsAndChannelsHelp"));
                return;
            } else if (i == privacySettingsActivity6.w) {
                r3cVar.setText(on6.M0(2131745150, "SessionsSettingsInfo"));
                return;
            } else if (i == privacySettingsActivity6.R) {
                r3cVar.setText(on6.M0(2131745287, "SecretWebPageInfo"));
                return;
            } else if (i == privacySettingsActivity6.M) {
                r3cVar.setText(on6.M0(2131746457, "PrivacyBotsInfo"));
                return;
            } else if (i == privacySettingsActivity6.h) {
                r3cVar.setText(on6.M0(2131746424, null));
                return;
            } else if (i == privacySettingsActivity6.P) {
                r3cVar.setText(on6.M0(2131743930, "SuggestContactsInfo"));
                return;
            } else if (i == privacySettingsActivity6.y) {
                r3cVar.setText(on6.M0(2131754155, "ArchiveAndMuteInfo"));
                return;
            } else {
                return;
            }
        }
        if (co9Var.a.getTag() != null && ((Integer) co9Var.a.getTag()).intValue() == i) {
            z = true;
        } else {
            z = false;
        }
        co9Var.a.setTag(Integer.valueOf(i));
        z4c z4cVar = (z4c) co9Var.a;
        z4cVar.setBetterLayout(true);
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
                        str8 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 0);
                        z6 = false;
                    }
                    z4cVar.c(on6.M0(2131746423, "PrivacyLastSeen"), str8, false, true);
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
                                                    int i36 = 2131747359;
                                                    if (i != i12) {
                                                        i13 = privacySettingsActivity16.noncontactsRow;
                                                        PrivacySettingsActivity privacySettingsActivity17 = this.d;
                                                        if (i == i13) {
                                                            if (privacySettingsActivity17.c0) {
                                                                i36 = 2131751738;
                                                            } else if (privacySettingsActivity17.b0) {
                                                                i36 = 2131751737;
                                                            }
                                                            String M06 = on6.M0(i36, null);
                                                            if (this.d.getMessagesController().q4.x2.f && !this.d.getMessagesController().q4.U1.f) {
                                                                H0 = on6.M0(2131746418, null);
                                                            } else {
                                                                H0 = this.d.H0(on6.M0(2131746418, null));
                                                            }
                                                            i18 = this.d.musicRow;
                                                            if (i18 != -1) {
                                                                z3 = true;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            z4cVar.c(H0, M06, false, z3);
                                                        } else if (i != privacySettingsActivity17.K) {
                                                            i14 = privacySettingsActivity17.deleteAccountRow;
                                                            PrivacySettingsActivity privacySettingsActivity18 = this.d;
                                                            if (i != i14) {
                                                                i15 = privacySettingsActivity18.paymentsClearRow;
                                                                if (i == i15) {
                                                                    z4cVar.b(on6.M0(2131746405, "PrivacyPaymentsClear"), true);
                                                                } else {
                                                                    PrivacySettingsActivity privacySettingsActivity19 = this.d;
                                                                    if (i != privacySettingsActivity19.L) {
                                                                        i16 = privacySettingsActivity19.secretMapRow;
                                                                        if (i != i16) {
                                                                            i17 = this.d.contactsDeleteRow;
                                                                            if (i == i17) {
                                                                                z4cVar.b(on6.M0(2131743816, "SyncContactsDelete"), true);
                                                                            }
                                                                        } else {
                                                                            int i37 = hwa.k0;
                                                                            if (i37 != 0) {
                                                                                if (i37 != 1) {
                                                                                    if (i37 != 2) {
                                                                                        M0 = on6.M0(2131748366, "MapPreviewProviderYandex");
                                                                                    } else {
                                                                                        M0 = on6.M0(2131748369, "MapPreviewProviderNobody");
                                                                                    }
                                                                                } else {
                                                                                    M0 = on6.M0(2131748370, "MapPreviewProviderGoogle");
                                                                                }
                                                                            } else {
                                                                                M0 = on6.M0(2131748368, "MapPreviewProviderTelegram");
                                                                            }
                                                                            z4cVar.c(on6.M0(2131748371, "MapPreviewProvider"), M0, this.d.V, true);
                                                                            this.d.V = false;
                                                                        }
                                                                    } else {
                                                                        z4cVar.b(on6.M0(2131746470, null), true);
                                                                    }
                                                                }
                                                            } else {
                                                                if (privacySettingsActivity18.getContactsController().K != 2) {
                                                                    z2 = true;
                                                                } else {
                                                                    int i38 = this.d.getContactsController().L;
                                                                    if (i38 <= 182) {
                                                                        str8 = on6.G(i38 / 30, "Months", new Object[0]);
                                                                    } else if (i38 == 365) {
                                                                        str8 = on6.G(12, "Months", new Object[0]);
                                                                    } else if (i38 == 548) {
                                                                        str8 = on6.G(18, "Months", new Object[0]);
                                                                    } else if (i38 == 730) {
                                                                        str8 = on6.G(24, "Months", new Object[0]);
                                                                    } else if (i38 > 30) {
                                                                        str8 = on6.G((int) Math.round(i38 / 30.0d), "Months", new Object[0]);
                                                                    } else {
                                                                        str8 = on6.G(i38, "Days", new Object[0]);
                                                                    }
                                                                    z2 = false;
                                                                }
                                                                z4cVar.c(on6.M0(2131751554, "DeleteAccountIfAwayFor3"), str8, this.d.U, false);
                                                                this.d.U = false;
                                                            }
                                                        } else {
                                                            z4cVar.b(on6.M0(2131743757, "TelegramPassport"), true);
                                                        }
                                                    } else {
                                                        if (privacySettingsActivity16.getContactsController().t(8)) {
                                                            I0 = null;
                                                            z4 = true;
                                                            b = 30;
                                                        } else {
                                                            if (!this.d.getUserConfig().p()) {
                                                                I0 = on6.M0(2131747359, null);
                                                            } else {
                                                                I0 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 8);
                                                            }
                                                            z4 = false;
                                                        }
                                                        SpannableStringBuilder H02 = this.d.H0(on6.M0(2131746366, null));
                                                        i19 = this.d.noncontactsRow;
                                                        if (i19 != -1) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = false;
                                                        }
                                                        z4cVar.c(H02, I0, false, z5);
                                                        m7c.s(z4cVar.getValueImageView(), j6c.g6, null, PorterDuff.Mode.MULTIPLY);
                                                        z9 = z4;
                                                    }
                                                } else {
                                                    if (privacySettingsActivity15.getContactsController().t(5)) {
                                                        z6 = true;
                                                        b = 30;
                                                    } else {
                                                        str8 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 5);
                                                        z6 = false;
                                                    }
                                                    z4cVar.c(on6.M0(2131746445, "PrivacyForwards"), str8, false, true);
                                                }
                                            } else {
                                                if (privacySettingsActivity14.getContactsController().t(12)) {
                                                    I02 = null;
                                                    z2 = true;
                                                    b = 30;
                                                } else {
                                                    I02 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 12);
                                                    z2 = false;
                                                }
                                                z4cVar.c(on6.M0(2131746437, null), I02, false, true);
                                            }
                                        } else {
                                            if (privacySettingsActivity13.getContactsController().t(11)) {
                                                I03 = null;
                                                z2 = true;
                                                b = 30;
                                            } else {
                                                I03 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 11);
                                                z2 = false;
                                            }
                                            z4cVar.c(on6.M0(2131746468, null), I03, false, true);
                                        }
                                    } else {
                                        if (privacySettingsActivity12.getContactsController().t(14)) {
                                            I04 = null;
                                            z2 = true;
                                            b = 30;
                                        } else {
                                            I04 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 14);
                                            z2 = false;
                                        }
                                        z4cVar.c(on6.M0(2131746412, null), I04, false, true);
                                    }
                                } else {
                                    if (privacySettingsActivity11.getContactsController().t(9)) {
                                        z6 = true;
                                        b = 30;
                                    } else {
                                        str8 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 9);
                                        z6 = false;
                                    }
                                    z4cVar.c(on6.M0(2131746475, "PrivacyBio"), str8, false, true);
                                }
                            } else {
                                if (privacySettingsActivity10.getContactsController().t(4)) {
                                    z6 = true;
                                    b = 30;
                                } else {
                                    str8 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 4);
                                    z6 = false;
                                }
                                z4cVar.c(on6.M0(2131746385, "PrivacyProfilePhoto"), str8, false, true);
                            }
                        } else {
                            if (privacySettingsActivity9.getContactsController().t(2)) {
                                z6 = true;
                                b = 30;
                            } else {
                                str8 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 2);
                                z6 = false;
                            }
                            z4cVar.c(on6.M0(2131752571, "Calls"), str8, false, true);
                        }
                    } else {
                        if (privacySettingsActivity8.getContactsController().t(1)) {
                            I05 = null;
                            z2 = true;
                            b = 30;
                        } else {
                            I05 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 1);
                            z2 = false;
                        }
                        z4cVar.c(on6.M0(2131746425, null), I05, false, false);
                    }
                    z9 = z2;
                }
            } else {
                if (privacySettingsActivity7.getContactsController().t(6)) {
                    z6 = true;
                    b = 30;
                } else {
                    str8 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 6);
                    z6 = false;
                }
                z4cVar.c(on6.M0(2131746398, "PrivacyPhone"), str8, false, true);
            }
            z9 = z6;
        } else {
            z4cVar.b(on6.M0(2131742330, "WebSessionsTitle"), false);
        }
        z4cVar.r = z9;
        z4cVar.H = b;
        if (!z) {
            if (z9) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            z4cVar.y = f;
        } else {
            z4cVar.I = true;
        }
        z4cVar.invalidate();
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View z4cVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            z4cVar = new f3c(context);
                        } else {
                            z4cVar = new b3c(context);
                        }
                    } else {
                        z4cVar = new aua(context, (le9) null);
                    }
                } else {
                    z4cVar = new qq5(context);
                }
            } else {
                z4cVar = new r3c(context);
            }
        } else {
            z4cVar = new z4c(context);
        }
        return new co9(z4cVar);
    }
}
