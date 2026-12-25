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
public final class v39 extends tn9 {
    public final Context c;
    public final PrivacySettingsActivity d;

    public v39(PrivacySettingsActivity privacySettingsActivity, Context context) {
        this.d = privacySettingsActivity;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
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
        int b = vo9Var.b();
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
    public final void t(vo9 vo9Var, int i) {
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
        int i31 = vo9Var.f;
        byte b = 16;
        String str8 = null;
        boolean z9 = false;
        boolean z10 = true;
        if (i31 != 0) {
            if (i31 != 1) {
                if (i31 != 2) {
                    if (i31 != 3) {
                        if (i31 == 5) {
                            View view = vo9Var.a;
                            w3c w3cVar = (w3c) view;
                            if (view.getTag() != null && ((Integer) vo9Var.a.getTag()).intValue() == i) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            vo9Var.a.setTag(Integer.valueOf(i));
                            w3cVar.setPrioritizeTitleOverValue(false);
                            i24 = this.d.autoDeleteMesages;
                            PrivacySettingsActivity privacySettingsActivity = this.d;
                            if (i == i24) {
                                int i32 = privacySettingsActivity.getUserConfig().t0;
                                if (i32 == -1) {
                                    str7 = null;
                                    z9 = true;
                                } else {
                                    if (i32 > 0) {
                                        M03 = uo6.c0(i32 * 60);
                                    } else {
                                        M03 = uo6.M0(2131747004, "PasswordOff");
                                    }
                                    str7 = M03;
                                }
                                w3cVar.u(uo6.M0(2131753804, "AutoDeleteMessages"), str7, true, 2131232032, true);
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
                                                            str = uo6.M0(2131753636, "BlockedEmpty");
                                                        } else if (i33 > 0) {
                                                            str = String.format(uo6.D0().y, "%d", Integer.valueOf(i33));
                                                        } else {
                                                            z9 = true;
                                                            str = str9;
                                                        }
                                                        w3cVar.u(uo6.M0(2131753635, "BlockedUsers"), str, true, 2131232034, true);
                                                    }
                                                } else {
                                                    if (xwa.q.length() != 0) {
                                                        M02 = uo6.M0(2131747003, null);
                                                    } else {
                                                        M02 = uo6.M0(2131747004, null);
                                                    }
                                                    w3cVar.u(uo6.M0(2131747222, null), M02, true, 2131232050, true);
                                                }
                                            } else {
                                                ArrayList arrayList = privacySettingsActivity4.e;
                                                if (arrayList == null) {
                                                    z9 = true;
                                                    str2 = str9;
                                                } else if (arrayList.size() == 1 && w3cVar.c.getPaint().measureText(((TL_account.Passkey) this.d.e.get(0)).name) < cn.q.x / 3.0f) {
                                                    str2 = ((TL_account.Passkey) this.d.e.get(0)).name;
                                                } else if (this.d.e.size() > 0) {
                                                    str2 = this.d.e.size() + "";
                                                } else {
                                                    str2 = uo6.M0(2131747004, null);
                                                }
                                                w3cVar.u(uo6.M0(2131747216, null), str2, true, 2131232047, true);
                                            }
                                        } else {
                                            TL_account.Password password = privacySettingsActivity3.d;
                                            int i34 = 2131231774;
                                            if (password == null) {
                                                i30 = 2131231774;
                                                z9 = true;
                                                str4 = str9;
                                            } else {
                                                if (password.has_password) {
                                                    i34 = 2131231775;
                                                    str3 = uo6.M0(2131747003, null);
                                                } else {
                                                    str3 = uo6.M0(2131747004, null);
                                                }
                                                i30 = i34;
                                                str4 = str3;
                                            }
                                            w3cVar.u(uo6.M0(2131743387, null), str4, true, i30, true);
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
                                                valueOf.setSpan(new w5c(obj, 0), indexOf, i35, 0);
                                            }
                                            z8 = false;
                                            str5 = valueOf;
                                        }
                                        w3cVar.setPrioritizeTitleOverValue(true);
                                        String M04 = uo6.M0(2131751125, null);
                                        w3cVar.y = w3cVar.getDefaultImageLeft();
                                        w3cVar.s = w3cVar.c(false);
                                        q4b q4bVar = w3cVar.a;
                                        q4bVar.l(M04, false);
                                        q4bVar.i(null);
                                        q4b q4bVar2 = w3cVar.d;
                                        q4bVar2.setVisibility(0);
                                        q4bVar2.l(str5, false);
                                        w3cVar.c.setVisibility(8);
                                        w3cVar.h.setVisibility(8);
                                        yi9 yi9Var = w3cVar.e;
                                        yi9Var.setVisibility(0);
                                        yi9Var.setTranslationX(0.0f);
                                        yi9Var.setTranslationY(0.0f);
                                        yi9Var.setPadding(0, cn.M(7.0f), 0, 0);
                                        yi9Var.setImageResource(2131232040);
                                        w3cVar.r = true;
                                        w3cVar.setWillNotDraw(false);
                                        Switch r1 = w3cVar.f;
                                        if (r1 != null) {
                                            r1.setVisibility(8);
                                        }
                                        pn pnVar = w3cVar.P;
                                        if (pnVar != null) {
                                            pnVar.g(null, false);
                                        }
                                        z9 = z8;
                                    }
                                } else {
                                    if (privacySettingsActivity.e0.p0() == 0) {
                                        if (this.d.getMessagesController().a == 0) {
                                            z9 = true;
                                            str6 = str9;
                                        } else {
                                            str6 = String.format(uo6.D0().y, "%d", Integer.valueOf(this.d.getMessagesController().a));
                                        }
                                    } else {
                                        str6 = String.format(uo6.D0().y, "%d", Integer.valueOf(this.d.e0.p0()));
                                    }
                                    this.d.getMessagesController().a = this.d.e0.p0();
                                    w3cVar.u(uo6.M0(2131745107, null), str6, true, 2131232038, false);
                                }
                            }
                            w3cVar.h(16, z9, z7);
                            return;
                        }
                        return;
                    }
                    a4c a4cVar = (a4c) vo9Var.a;
                    i20 = this.d.secretWebpageRow;
                    if (i != i20) {
                        i21 = this.d.contactsSyncRow;
                        if (i != i21) {
                            i22 = this.d.contactsSuggestRow;
                            if (i != i22) {
                                i23 = this.d.newChatsRow;
                                if (i == i23) {
                                    a4cVar.f(uo6.M0(2131754124, "ArchiveAndMute"), this.d.a0, false);
                                    return;
                                }
                                return;
                            }
                            a4cVar.f(uo6.M0(2131743861, "SuggestContacts"), this.d.Z, false);
                            return;
                        }
                        a4cVar.f(uo6.M0(2131743747, "SyncContacts"), this.d.X, true);
                        return;
                    }
                    String M05 = uo6.M0(2131745246, "SecretWebPage");
                    if (this.d.getMessagesController().E2 != 1) {
                        z10 = false;
                    }
                    a4cVar.f(M05, z10, false);
                    return;
                }
                tr5 tr5Var = (tr5) vo9Var.a;
                PrivacySettingsActivity privacySettingsActivity5 = this.d;
                if (i == privacySettingsActivity5.f) {
                    tr5Var.setText(uo6.M0(2131746335, "PrivacyTitle"));
                    return;
                } else if (i == 0) {
                    tr5Var.setText(uo6.M0(2131745238, "SecurityTitle"));
                    return;
                } else if (i == privacySettingsActivity5.H) {
                    tr5Var.setText(uo6.M0(2131751441, "DeleteMyAccount"));
                    return;
                } else if (i == privacySettingsActivity5.Q) {
                    tr5Var.setText(uo6.M0(2131745257, "SecretChat"));
                    return;
                } else if (i == privacySettingsActivity5.J) {
                    tr5Var.setText(uo6.M0(2131746416, "PrivacyBots"));
                    return;
                } else if (i == privacySettingsActivity5.O) {
                    tr5Var.setText(uo6.M0(2131751703, "Contacts"));
                    return;
                } else if (i == privacySettingsActivity5.x) {
                    tr5Var.setText(uo6.M0(2131747919, "NewChatsFromNonContacts"));
                    return;
                } else {
                    return;
                }
            }
            m4c m4cVar = (m4c) vo9Var.a;
            PrivacySettingsActivity privacySettingsActivity6 = this.d;
            if (i == privacySettingsActivity6.I) {
                m4cVar.setText(uo6.M0(2131751520, "DeleteAccountHelp"));
                return;
            } else if (i == privacySettingsActivity6.r) {
                m4cVar.setText(uo6.M0(2131749023, "GroupsAndChannelsHelp"));
                return;
            } else if (i == privacySettingsActivity6.w) {
                m4cVar.setText(uo6.M0(2131745108, "SessionsSettingsInfo"));
                return;
            } else if (i == privacySettingsActivity6.R) {
                m4cVar.setText(uo6.M0(2131745245, "SecretWebPageInfo"));
                return;
            } else if (i == privacySettingsActivity6.M) {
                m4cVar.setText(uo6.M0(2131746415, "PrivacyBotsInfo"));
                return;
            } else if (i == privacySettingsActivity6.h) {
                m4cVar.setText(uo6.M0(2131746382, null));
                return;
            } else if (i == privacySettingsActivity6.P) {
                m4cVar.setText(uo6.M0(2131743859, "SuggestContactsInfo"));
                return;
            } else if (i == privacySettingsActivity6.y) {
                m4cVar.setText(uo6.M0(2131754123, "ArchiveAndMuteInfo"));
                return;
            } else {
                return;
            }
        }
        if (vo9Var.a.getTag() != null && ((Integer) vo9Var.a.getTag()).intValue() == i) {
            z = true;
        } else {
            z = false;
        }
        vo9Var.a.setTag(Integer.valueOf(i));
        u5c u5cVar = (u5c) vo9Var.a;
        u5cVar.setBetterLayout(true);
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
                    u5cVar.c(uo6.M0(2131746381, "PrivacyLastSeen"), str8, false, true);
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
                                                    int i36 = 2131747318;
                                                    if (i != i12) {
                                                        i13 = privacySettingsActivity16.noncontactsRow;
                                                        PrivacySettingsActivity privacySettingsActivity17 = this.d;
                                                        if (i == i13) {
                                                            if (privacySettingsActivity17.c0) {
                                                                i36 = 2131751702;
                                                            } else if (privacySettingsActivity17.b0) {
                                                                i36 = 2131751701;
                                                            }
                                                            String M06 = uo6.M0(i36, null);
                                                            if (this.d.getMessagesController().r4.C2.f && !this.d.getMessagesController().r4.Z1.f) {
                                                                H0 = uo6.M0(2131746376, null);
                                                            } else {
                                                                H0 = this.d.H0(uo6.M0(2131746376, null));
                                                            }
                                                            i18 = this.d.musicRow;
                                                            if (i18 != -1) {
                                                                z3 = true;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            u5cVar.c(H0, M06, false, z3);
                                                        } else if (i != privacySettingsActivity17.K) {
                                                            i14 = privacySettingsActivity17.deleteAccountRow;
                                                            PrivacySettingsActivity privacySettingsActivity18 = this.d;
                                                            if (i != i14) {
                                                                i15 = privacySettingsActivity18.paymentsClearRow;
                                                                if (i == i15) {
                                                                    u5cVar.b(uo6.M0(2131746363, "PrivacyPaymentsClear"), true);
                                                                } else {
                                                                    PrivacySettingsActivity privacySettingsActivity19 = this.d;
                                                                    if (i != privacySettingsActivity19.L) {
                                                                        i16 = privacySettingsActivity19.secretMapRow;
                                                                        if (i != i16) {
                                                                            i17 = this.d.contactsDeleteRow;
                                                                            if (i == i17) {
                                                                                u5cVar.b(uo6.M0(2131743745, "SyncContactsDelete"), true);
                                                                            }
                                                                        } else {
                                                                            int i37 = xwa.j0;
                                                                            if (i37 != 0) {
                                                                                if (i37 != 1) {
                                                                                    if (i37 != 2) {
                                                                                        M0 = uo6.M0(2131748323, "MapPreviewProviderYandex");
                                                                                    } else {
                                                                                        M0 = uo6.M0(2131748326, "MapPreviewProviderNobody");
                                                                                    }
                                                                                } else {
                                                                                    M0 = uo6.M0(2131748327, "MapPreviewProviderGoogle");
                                                                                }
                                                                            } else {
                                                                                M0 = uo6.M0(2131748325, "MapPreviewProviderTelegram");
                                                                            }
                                                                            u5cVar.c(uo6.M0(2131748328, "MapPreviewProvider"), M0, this.d.V, true);
                                                                            this.d.V = false;
                                                                        }
                                                                    } else {
                                                                        u5cVar.b(uo6.M0(2131746428, null), true);
                                                                    }
                                                                }
                                                            } else {
                                                                if (privacySettingsActivity18.getContactsController().K != 2) {
                                                                    z2 = true;
                                                                } else {
                                                                    int i38 = this.d.getContactsController().L;
                                                                    if (i38 <= 182) {
                                                                        str8 = uo6.G(i38 / 30, "Months", new Object[0]);
                                                                    } else if (i38 == 365) {
                                                                        str8 = uo6.G(12, "Months", new Object[0]);
                                                                    } else if (i38 == 548) {
                                                                        str8 = uo6.G(18, "Months", new Object[0]);
                                                                    } else if (i38 == 730) {
                                                                        str8 = uo6.G(24, "Months", new Object[0]);
                                                                    } else if (i38 > 30) {
                                                                        str8 = uo6.G((int) Math.round(i38 / 30.0d), "Months", new Object[0]);
                                                                    } else {
                                                                        str8 = uo6.G(i38, "Days", new Object[0]);
                                                                    }
                                                                    z2 = false;
                                                                }
                                                                u5cVar.c(uo6.M0(2131751518, "DeleteAccountIfAwayFor3"), str8, this.d.U, false);
                                                                this.d.U = false;
                                                            }
                                                        } else {
                                                            u5cVar.b(uo6.M0(2131743686, "TelegramPassport"), true);
                                                        }
                                                    } else {
                                                        if (privacySettingsActivity16.getContactsController().t(8)) {
                                                            I0 = null;
                                                            z4 = true;
                                                            b = 30;
                                                        } else {
                                                            if (!this.d.getUserConfig().p()) {
                                                                I0 = uo6.M0(2131747318, null);
                                                            } else {
                                                                I0 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 8);
                                                            }
                                                            z4 = false;
                                                        }
                                                        SpannableStringBuilder H02 = this.d.H0(uo6.M0(2131746324, null));
                                                        i19 = this.d.noncontactsRow;
                                                        if (i19 != -1) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = false;
                                                        }
                                                        u5cVar.c(H02, I0, false, z5);
                                                        f8c.s(u5cVar.getValueImageView(), d7c.g6, null, PorterDuff.Mode.MULTIPLY);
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
                                                    u5cVar.c(uo6.M0(2131746403, "PrivacyForwards"), str8, false, true);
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
                                                u5cVar.c(uo6.M0(2131746395, null), I02, false, true);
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
                                            u5cVar.c(uo6.M0(2131746426, null), I03, false, true);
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
                                        u5cVar.c(uo6.M0(2131746370, null), I04, false, true);
                                    }
                                } else {
                                    if (privacySettingsActivity11.getContactsController().t(9)) {
                                        z6 = true;
                                        b = 30;
                                    } else {
                                        str8 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 9);
                                        z6 = false;
                                    }
                                    u5cVar.c(uo6.M0(2131746433, "PrivacyBio"), str8, false, true);
                                }
                            } else {
                                if (privacySettingsActivity10.getContactsController().t(4)) {
                                    z6 = true;
                                    b = 30;
                                } else {
                                    str8 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 4);
                                    z6 = false;
                                }
                                u5cVar.c(uo6.M0(2131746343, "PrivacyProfilePhoto"), str8, false, true);
                            }
                        } else {
                            if (privacySettingsActivity9.getContactsController().t(2)) {
                                z6 = true;
                                b = 30;
                            } else {
                                str8 = PrivacySettingsActivity.I0(this.d.getAccountInstance(), 2);
                                z6 = false;
                            }
                            u5cVar.c(uo6.M0(2131752539, "Calls"), str8, false, true);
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
                        u5cVar.c(uo6.M0(2131746383, null), I05, false, false);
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
                u5cVar.c(uo6.M0(2131746356, "PrivacyPhone"), str8, false, true);
            }
            z9 = z6;
        } else {
            u5cVar.b(uo6.M0(2131742257, "WebSessionsTitle"), false);
        }
        u5cVar.r = z9;
        u5cVar.H = b;
        if (!z) {
            if (z9) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            u5cVar.y = f;
        } else {
            u5cVar.I = true;
        }
        u5cVar.invalidate();
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View u5cVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            u5cVar = new a4c(context);
                        } else {
                            u5cVar = new w3c(context);
                        }
                    } else {
                        u5cVar = new qua(context, (hd9) null);
                    }
                } else {
                    u5cVar = new tr5(context);
                }
            } else {
                u5cVar = new m4c(context);
            }
        } else {
            u5cVar = new u5c(context);
        }
        return new vo9(u5cVar);
    }
}
