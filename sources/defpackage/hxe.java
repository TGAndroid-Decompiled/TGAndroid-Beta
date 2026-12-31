package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hxe extends qb9 {
    public final Context c;
    public final ArrayList d;
    public final boolean e;
    public final kxe f;

    public hxe(kxe kxeVar, Context context) {
        boolean z;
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
        iqb iqbVar;
        long j;
        int i18;
        ps0 ps0Var;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        this.f = kxeVar;
        byte b = kxeVar.b;
        if (b == 0 && Utilities.b.nextInt(100) <= 1) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.c = context;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int i27 = currentTimeMillis - 3600;
        if (b == 2) {
            if (kxeVar.O1 >= 0) {
                fac facVar = new fac();
                if (kxeVar.G1 instanceof g5g) {
                    facVar.message = rf6.M0(2131753701, null);
                } else {
                    facVar.message = rf6.M0(2131753693, null);
                }
                facVar.date = currentTimeMillis - 3540;
                facVar.dialog_id = 1L;
                facVar.flags = 259;
                facVar.id = 1;
                facVar.media = new mfc();
                facVar.out = true;
                ?? tLObject = new TLObject();
                facVar.from_id = tLObject;
                i24 = ((e) kxeVar).currentAccount;
                tLObject.user_id = zhf.h(i24).e();
                ?? tLObject2 = new TLObject();
                facVar.peer_id = tLObject2;
                i25 = ((e) kxeVar).currentAccount;
                tLObject2.user_id = zhf.h(i25).e();
                i26 = ((e) kxeVar).currentAccount;
                ps0 ps0Var2 = new ps0(i26, facVar, true, false, (byte) 10);
                ps0Var2.T = 1L;
                ps0Var2.S1 = false;
                arrayList.add(ps0Var2);
            }
            fac facVar2 = new fac();
            if (kxeVar.O1 < 0) {
                iqbVar = kxeVar.getMessagesController().O0(Long.valueOf(-kxeVar.O1));
            } else {
                iqbVar = null;
            }
            if (iqbVar != null) {
                facVar2.message = rf6.M0(2131752392, null);
                fac facVar3 = new fac();
                facVar3.message = rf6.M0(2131752390, null);
                iqb iqbVar2 = iqbVar;
                i23 = ((e) kxeVar).currentAccount;
                j = 0;
                ps0 ps0Var3 = new ps0(i23, facVar3, true, false, (byte) 11);
                ?? tLObject3 = new TLObject();
                facVar2.from_id = tLObject3;
                tLObject3.channel_id = iqbVar2.id;
                ?? tLObject4 = new TLObject();
                facVar2.peer_id = tLObject4;
                tLObject4.channel_id = iqbVar2.id;
                ps0Var = ps0Var3;
            } else {
                j = 0;
                if (kxeVar.O1 != 0) {
                    facVar2.message = rf6.M0(2131753700, null);
                } else if (kxeVar.G1 instanceof g5g) {
                    facVar2.message = rf6.M0(2131753702, null);
                } else {
                    facVar2.message = rf6.M0(2131753694, null);
                }
                facVar2.from_id = new TLObject();
                ?? tLObject5 = new TLObject();
                facVar2.peer_id = tLObject5;
                i18 = ((e) kxeVar).currentAccount;
                tLObject5.user_id = zhf.h(i18).e();
                ps0Var = null;
            }
            int i28 = currentTimeMillis - 3540;
            facVar2.date = i28;
            facVar2.dialog_id = 1L;
            facVar2.flags = 265;
            facVar2.id = 1;
            facVar2.media = new mfc();
            facVar2.out = false;
            i19 = ((e) kxeVar).currentAccount;
            ps0 ps0Var4 = new ps0(i19, facVar2, (z77) ps0Var, true, false);
            if (ps0Var != null) {
                ps0Var4.D0 = rf6.M0(2131752391, null);
            }
            ps0Var4.T = 1L;
            ps0Var4.S1 = false;
            arrayList.add(ps0Var4);
            if (kxeVar.O1 != j && kxeVar.v0 == null) {
                s8d b2 = kxeVar.getMessagesController().b2(Long.valueOf(kxeVar.O1));
                fac facVar4 = new fac();
                facVar4.message = "";
                i20 = ((e) kxeVar).currentAccount;
                z77 z77Var = new z77(i20, facVar4, true, false);
                z77Var.T = 1L;
                z77Var.U = na2.f;
                arrayList.add(z77Var);
                fac facVar5 = new fac();
                if (b2 != null) {
                    facVar5.message = rf6.a0(null, null, 2131752167, iif.k(b2, true));
                } else {
                    facVar5.message = rf6.M0(2131752393, null);
                }
                facVar5.date = i28;
                facVar5.dialog_id = 1L;
                facVar5.flags = 265;
                facVar5.from_id = new TLObject();
                facVar5.id = 1;
                facVar5.media = new mfc();
                facVar5.out = false;
                ?? tLObject6 = new TLObject();
                facVar5.peer_id = tLObject6;
                i21 = ((e) kxeVar).currentAccount;
                tLObject6.user_id = zhf.h(i21).e();
                i22 = ((e) kxeVar).currentAccount;
                z77 z77Var2 = new z77(i22, facVar5, true, false);
                z77Var2.T = 1L;
                z77Var2.S1 = false;
                z77Var2.U = na2.b;
                arrayList.add(z77Var2);
            }
        } else if (b == 1) {
            fac facVar6 = new fac();
            mfc mfcVar = new mfc();
            facVar6.media = mfcVar;
            mfcVar.document = new TLRPC.TL_document();
            TLRPC.Document document = facVar6.media.document;
            document.mime_type = "audio/mp3";
            document.file_reference = new byte[0];
            document.id = -2147483648L;
            document.size = 2621440L;
            document.dc_id = Integer.MIN_VALUE;
            ?? tLObject7 = new TLObject();
            tLObject7.file_name = rf6.M0(2131747854, null).concat(".mp3");
            facVar6.media.document.attributes.add(tLObject7);
            int i29 = currentTimeMillis - 3540;
            facVar6.date = i29;
            facVar6.dialog_id = 1L;
            facVar6.flags = 259;
            ?? tLObject8 = new TLObject();
            facVar6.from_id = tLObject8;
            tLObject8.user_id = zhf.h(zhf.w0).e();
            facVar6.id = 1;
            facVar6.out = true;
            ?? tLObject9 = new TLObject();
            facVar6.peer_id = tLObject9;
            tLObject9.user_id = 0L;
            z77 z77Var3 = new z77(zhf.w0, facVar6, true, false);
            boolean z2 = n21.a;
            fac facVar7 = new fac();
            String M0 = rf6.M0(2131747857, null);
            StringBuilder sb = new StringBuilder(M0);
            int indexOf = M0.indexOf(42);
            int lastIndexOf = M0.lastIndexOf(42);
            if (indexOf != -1 && lastIndexOf != -1) {
                sb.replace(lastIndexOf, lastIndexOf + 1, "");
                sb.replace(indexOf, indexOf + 1, "");
                ?? tLObject10 = new TLObject();
                tLObject10.offset = indexOf;
                tLObject10.length = (lastIndexOf - indexOf) - 1;
                tLObject10.url = "https://telegram.org";
                facVar7.entities.add(tLObject10);
            }
            facVar7.message = sb.toString();
            facVar7.date = currentTimeMillis - 2640;
            facVar7.dialog_id = 1L;
            facVar7.flags = 259;
            ?? tLObject11 = new TLObject();
            facVar7.from_id = tLObject11;
            tLObject11.user_id = zhf.h(zhf.w0).e();
            facVar7.id = 1;
            facVar7.media = new mfc();
            facVar7.out = true;
            ?? tLObject12 = new TLObject();
            facVar7.peer_id = tLObject12;
            tLObject12.user_id = 0L;
            z77 z77Var4 = new z77(zhf.w0, facVar7, true, false);
            z77Var4.S1 = false;
            z77Var4.T = 1L;
            arrayList.add(z77Var4);
            fac facVar8 = new fac();
            facVar8.message = rf6.M0(2131747858, null);
            facVar8.date = i29;
            facVar8.dialog_id = 1L;
            facVar8.flags = 265;
            facVar8.from_id = new TLObject();
            facVar8.id = 1;
            ihc ihcVar = new ihc();
            facVar8.reply_to = ihcVar;
            ihcVar.flags |= 16;
            ihcVar.reply_to_msg_id = 5;
            facVar8.media = new mfc();
            facVar8.out = false;
            ?? tLObject13 = new TLObject();
            facVar8.peer_id = tLObject13;
            tLObject13.user_id = zhf.h(zhf.w0).e();
            z77 z77Var5 = new z77(zhf.w0, facVar8, true, false);
            z77Var5.D0 = rf6.M0(2131747856, null);
            z77Var4.D0 = "Test User";
            z77Var5.T = 1L;
            z77Var5.S1 = false;
            z77Var5.C = z77Var3;
            z77Var4.C = z77Var5;
            arrayList.add(z77Var5);
            arrayList.add(z77Var3);
            fac facVar9 = new fac();
            facVar9.date = currentTimeMillis - 3480;
            facVar9.dialog_id = 1L;
            facVar9.flags = 259;
            facVar9.out = false;
            facVar9.from_id = new TLObject();
            facVar9.id = 1;
            mfc mfcVar2 = new mfc();
            facVar9.media = mfcVar2;
            mfcVar2.flags |= 3;
            mfcVar2.document = new TLRPC.TL_document();
            TLRPC.Document document2 = facVar9.media.document;
            document2.mime_type = "audio/ogg";
            document2.file_reference = new byte[0];
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            tL_documentAttributeAudio.flags = 1028;
            tL_documentAttributeAudio.duration = 3.0d;
            tL_documentAttributeAudio.voice = true;
            tL_documentAttributeAudio.waveform = new byte[]{0, 4, 17, -50, -93, 86, -103, -45, -12, -26, 63, -25, -3, 109, -114, -54, -4, -1, -1, -1, -1, -29, -1, -1, -25, -1, -1, -97, -43, 57, -57, -108, 1, -91, -4, -47, 21, 99, 10, 97, 43, 45, 115, -112, -77, 51, -63, 66, 40, 34, -122, -116, 48, -124, 16, 66, -120, 16, 68, 16, 33, 4, 1};
            facVar9.media.document.attributes.add(tL_documentAttributeAudio);
            facVar9.out = true;
            ?? tLObject14 = new TLObject();
            facVar9.peer_id = tLObject14;
            tLObject14.user_id = 0L;
            i17 = ((e) kxeVar).currentAccount;
            z77 z77Var6 = new z77(i17, facVar9, true, false);
            z77Var6.i0 = 1;
            z77Var6.b0 = 0.3f;
            z77Var6.E0 = true;
            arrayList.add(z77Var6);
        } else if (z) {
            s8d s8dVar = new s8d();
            s8dVar.id = 2147483647L;
            s8dVar.first_name = "Me";
            s8d s8dVar2 = new s8d();
            s8dVar2.id = 2147483646L;
            s8dVar2.first_name = "Serj";
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(s8dVar);
            arrayList2.add(s8dVar2);
            i13 = ((e) kxeVar).currentAccount;
            gg7.w1(i13).o4(arrayList2, true);
            fac facVar10 = new fac();
            facVar10.message = "Guess why Half-Life 3 was never released.";
            int i30 = currentTimeMillis - 2640;
            facVar10.date = i30;
            facVar10.dialog_id = -1L;
            facVar10.flags = 259;
            facVar10.id = 2147483646;
            facVar10.media = new mfc();
            facVar10.out = false;
            ?? tLObject15 = new TLObject();
            facVar10.peer_id = tLObject15;
            tLObject15.chat_id = 1L;
            ?? tLObject16 = new TLObject();
            facVar10.from_id = tLObject16;
            tLObject16.user_id = s8dVar2.id;
            i14 = ((e) kxeVar).currentAccount;
            arrayList.add(new z77(i14, facVar10, true, false));
            fac facVar11 = new fac();
            facVar11.message = "No.\nAnd every unnecessary ping of the dev delays the release for 10 days.\nEvery request for ETA delays the release for 2 weeks.";
            facVar11.date = i30;
            facVar11.dialog_id = -1L;
            facVar11.flags = 259;
            facVar11.id = 1;
            facVar11.media = new mfc();
            facVar11.out = false;
            ?? tLObject17 = new TLObject();
            facVar11.peer_id = tLObject17;
            tLObject17.chat_id = 1L;
            ?? tLObject18 = new TLObject();
            facVar11.from_id = tLObject18;
            tLObject18.user_id = s8dVar2.id;
            i15 = ((e) kxeVar).currentAccount;
            arrayList.add(new z77(i15, facVar11, true, false));
            fac facVar12 = new fac();
            facVar12.message = "Is source code for Android coming anytime soon?";
            facVar12.date = currentTimeMillis - 3000;
            facVar12.dialog_id = -1L;
            facVar12.flags = 259;
            facVar12.id = 1;
            facVar12.media = new mfc();
            facVar12.out = false;
            ?? tLObject19 = new TLObject();
            facVar12.peer_id = tLObject19;
            tLObject19.chat_id = 1L;
            ?? tLObject20 = new TLObject();
            facVar12.from_id = tLObject20;
            tLObject20.user_id = s8dVar.id;
            i16 = ((e) kxeVar).currentAccount;
            arrayList.add(new z77(i16, facVar12, true, false));
        } else {
            fac facVar13 = new fac();
            facVar13.message = rf6.M0(2131743568, null);
            int i31 = currentTimeMillis - 3540;
            facVar13.date = i31;
            facVar13.dialog_id = 1L;
            facVar13.flags = 259;
            ?? tLObject21 = new TLObject();
            facVar13.from_id = tLObject21;
            i = ((e) kxeVar).currentAccount;
            tLObject21.user_id = zhf.h(i).e();
            facVar13.id = 1;
            facVar13.media = new mfc();
            facVar13.out = true;
            ?? tLObject22 = new TLObject();
            facVar13.peer_id = tLObject22;
            tLObject22.user_id = 0L;
            i2 = ((e) kxeVar).currentAccount;
            z77 z77Var7 = new z77(i2, facVar13, true, false);
            fac facVar14 = new fac();
            facVar14.message = rf6.M0(2131743567, null);
            facVar14.date = currentTimeMillis - 2640;
            facVar14.dialog_id = 1L;
            facVar14.flags = 259;
            ?? tLObject23 = new TLObject();
            facVar14.from_id = tLObject23;
            i3 = ((e) kxeVar).currentAccount;
            tLObject23.user_id = zhf.h(i3).e();
            facVar14.id = 1;
            facVar14.media = new mfc();
            facVar14.out = true;
            ?? tLObject24 = new TLObject();
            facVar14.peer_id = tLObject24;
            tLObject24.user_id = 0L;
            i4 = ((e) kxeVar).currentAccount;
            arrayList.add(new z77(i4, facVar14, true, false));
            fac facVar15 = new fac();
            facVar15.date = currentTimeMillis - 3470;
            facVar15.dialog_id = 1L;
            facVar15.flags = 259;
            facVar15.from_id = new TLObject();
            facVar15.id = 5;
            mfc mfcVar3 = new mfc();
            facVar15.media = mfcVar3;
            mfcVar3.flags |= 3;
            mfcVar3.document = new TLRPC.TL_document();
            TLRPC.Document document3 = facVar15.media.document;
            document3.mime_type = "audio/mp4";
            document3.file_reference = new byte[0];
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2 = new TLRPC.TL_documentAttributeAudio();
            tL_documentAttributeAudio2.duration = 243.0d;
            tL_documentAttributeAudio2.performer = rf6.M0(2131743563, null);
            tL_documentAttributeAudio2.title = rf6.M0(2131743562, null);
            facVar15.media.document.attributes.add(tL_documentAttributeAudio2);
            facVar15.out = false;
            ?? tLObject25 = new TLObject();
            facVar15.peer_id = tLObject25;
            i5 = ((e) kxeVar).currentAccount;
            tLObject25.user_id = zhf.h(i5).e();
            i6 = ((e) kxeVar).currentAccount;
            arrayList.add(new z77(i6, facVar15, true, false));
            fac facVar16 = new fac();
            facVar16.message = rf6.M0(2131743566, null);
            facVar16.date = i31;
            facVar16.dialog_id = 1L;
            facVar16.flags = 265;
            facVar16.from_id = new TLObject();
            facVar16.id = 1;
            ihc ihcVar2 = new ihc();
            facVar16.reply_to = ihcVar2;
            ihcVar2.flags |= 16;
            ihcVar2.reply_to_msg_id = 5;
            facVar16.media = new mfc();
            facVar16.out = false;
            ?? tLObject26 = new TLObject();
            facVar16.peer_id = tLObject26;
            i7 = ((e) kxeVar).currentAccount;
            tLObject26.user_id = zhf.h(i7).e();
            i8 = ((e) kxeVar).currentAccount;
            z77 z77Var8 = new z77(i8, facVar16, true, false);
            z77Var8.D0 = rf6.M0(2131743565, null);
            z77Var8.C = z77Var7;
            arrayList.add(z77Var8);
            fac facVar17 = new fac();
            facVar17.date = currentTimeMillis - 3480;
            facVar17.dialog_id = 1L;
            facVar17.flags = 259;
            ?? tLObject27 = new TLObject();
            facVar17.from_id = tLObject27;
            i9 = ((e) kxeVar).currentAccount;
            tLObject27.user_id = zhf.h(i9).e();
            facVar17.id = 1;
            mfc mfcVar4 = new mfc();
            facVar17.media = mfcVar4;
            mfcVar4.flags |= 3;
            mfcVar4.document = new TLRPC.TL_document();
            TLRPC.Document document4 = facVar17.media.document;
            document4.mime_type = "audio/ogg";
            document4.file_reference = new byte[0];
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio3 = new TLRPC.TL_documentAttributeAudio();
            tL_documentAttributeAudio3.flags = 1028;
            tL_documentAttributeAudio3.duration = 3.0d;
            tL_documentAttributeAudio3.voice = true;
            tL_documentAttributeAudio3.waveform = new byte[]{0, 4, 17, -50, -93, 86, -103, -45, -12, -26, 63, -25, -3, 109, -114, -54, -4, -1, -1, -1, -1, -29, -1, -1, -25, -1, -1, -97, -43, 57, -57, -108, 1, -91, -4, -47, 21, 99, 10, 97, 43, 45, 115, -112, -77, 51, -63, 66, 40, 34, -122, -116, 48, -124, 16, 66, -120, 16, 68, 16, 33, 4, 1};
            facVar17.media.document.attributes.add(tL_documentAttributeAudio3);
            facVar17.out = true;
            ?? tLObject28 = new TLObject();
            facVar17.peer_id = tLObject28;
            tLObject28.user_id = 0L;
            i10 = ((e) kxeVar).currentAccount;
            z77 z77Var9 = new z77(i10, facVar17, true, false);
            z77Var9.i0 = 1;
            z77Var9.b0 = 0.3f;
            z77Var9.E0 = true;
            arrayList.add(z77Var9);
            arrayList.add(z77Var7);
            fac facVar18 = new fac();
            facVar18.date = currentTimeMillis - 3590;
            facVar18.dialog_id = 1L;
            facVar18.flags = 257;
            facVar18.from_id = new TLObject();
            facVar18.id = 1;
            mfc mfcVar5 = new mfc();
            facVar18.media = mfcVar5;
            mfcVar5.flags |= 3;
            mfcVar5.photo = new TLRPC.TL_photo();
            TLRPC.Photo photo = facVar18.media.photo;
            photo.file_reference = new byte[0];
            photo.has_stickers = false;
            photo.id = 1L;
            photo.access_hash = 0L;
            photo.date = i27;
            TLRPC.TL_photoSize tL_photoSize = new TLRPC.TL_photoSize();
            tL_photoSize.size = 0;
            tL_photoSize.w = 500;
            tL_photoSize.h = 302;
            tL_photoSize.type = "s";
            tL_photoSize.location = new TLRPC.TL_fileLocationUnavailable();
            facVar18.media.photo.sizes.add(tL_photoSize);
            facVar18.message = rf6.M0(2131743564, null);
            facVar18.out = false;
            ?? tLObject29 = new TLObject();
            facVar18.peer_id = tLObject29;
            i11 = ((e) kxeVar).currentAccount;
            tLObject29.user_id = zhf.h(i11).e();
            i12 = ((e) kxeVar).currentAccount;
            z77 z77Var10 = new z77(i12, facVar18, true, false);
            z77Var10.E0 = true;
            arrayList.add(z77Var10);
        }
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    public final boolean E() {
        kxe kxeVar = this.f;
        byte b = kxeVar.b;
        if (kxeVar.E0 == null || b != 1 || kxeVar.n != 3 || kxeVar.w.g == 0) {
            if (kxeVar.D0 != null) {
                if (b != 2 && (b != 1 || kxeVar.n != 2)) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override
    public final int b() {
        int size = this.d.size();
        if (E()) {
            return size + 1;
        }
        return size;
    }

    @Override
    public final int d(int i) {
        if (E()) {
            if (i == 0) {
                if (this.f.n == 3) {
                    na2 na2Var = na2.a;
                    return 11;
                }
                na2 na2Var2 = na2.a;
                return 10;
            }
            i--;
        }
        if (i >= 0) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                return na2.c((z77) arrayList.get(i)).ordinal();
            }
        }
        na2 na2Var3 = na2.a;
        return 11;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        na2 na2Var = na2.P[rc9Var.f];
        if (na2Var != na2.w && na2Var != na2.x) {
            if (E()) {
                i--;
            }
            ArrayList arrayList = this.d;
            z77 z77Var = (z77) arrayList.get(i);
            View view = rc9Var.a;
            boolean z4 = view instanceof hc2;
            kxe kxeVar = this.f;
            if (z4) {
                hc2 hc2Var = (hc2) view;
                boolean z5 = false;
                hc2Var.l6 = false;
                int i2 = i - 1;
                int d = d(i2);
                int i3 = i + 1;
                int d2 = d(i3);
                if (!(z77Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == rc9Var.f) {
                    z77 z77Var2 = (z77) arrayList.get(i2);
                    if (z77Var2.c4() == z77Var.c4() && Math.abs(z77Var2.k.date - z77Var.k.date) <= 300) {
                        z = true;
                        if (d2 != rc9Var.f && i3 < arrayList.size()) {
                            z77 z77Var3 = (z77) arrayList.get(i3);
                            if (!(z77Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && z77Var3.c4() == z77Var.c4() && Math.abs(z77Var3.k.date - z77Var.k.date) <= 300) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            z2 = z3;
                        } else {
                            z2 = false;
                        }
                        if (!this.e || kxeVar.O1 < 0) {
                            z5 = true;
                        }
                        hc2Var.l6 = z5;
                        hc2Var.setFullyDraw(true);
                        hc2Var.O3(z77Var, null, z, z2, false);
                    }
                }
                z = false;
                if (d2 != rc9Var.f) {
                }
                z2 = false;
                if (!this.e) {
                }
                z5 = true;
                hc2Var.l6 = z5;
                hc2Var.setFullyDraw(true);
                hc2Var.O3(z77Var, null, z, z2, false);
            } else if (view instanceof wl1) {
                wl1 wl1Var = (wl1) view;
                wl1Var.setMessageObject(z77Var);
                wl1Var.setAlpha(1.0f);
                kxeVar.f1();
            }
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        yi8 yi8Var;
        hc2 hc2Var;
        int i2;
        na2 na2Var = na2.P[i];
        na2 na2Var2 = na2.a;
        kxe kxeVar = this.f;
        if (na2Var == na2Var2) {
            i2 = ((e) kxeVar).currentAccount;
            hc2 hc2Var2 = new hc2(this.c, i2, false, null, new xe(this, (byte) 4));
            hc2Var2.setDelegate(new yj2((byte) 29));
            hc2Var = hc2Var2;
        } else {
            boolean b = na2Var.b();
            Context context = this.c;
            if (b) {
                wl1 y = wl1.y(context, na2Var, false, kxeVar.a);
                y.setDelegate(new bj5((byte) 29));
                hc2Var = y;
            } else {
                if (na2Var == na2.w) {
                    if (kxeVar.D0.getParent() != null) {
                        ((ViewGroup) kxeVar.D0.getParent()).removeView(kxeVar.D0);
                    }
                    yi8Var = new yi8(context, (byte) 20);
                    yi8Var.addView(kxeVar.D0, g2i.e(-1, 76, 17));
                } else if (na2Var == na2.f) {
                    hc2Var = new b72(kxeVar.getParentActivity(), (byte) 29);
                } else {
                    if (kxeVar.E0.getParent() != null) {
                        ((ViewGroup) kxeVar.E0.getParent()).removeView(kxeVar.E0);
                    }
                    yi8Var = new yi8(context, (byte) 21);
                    yi8Var.addView(kxeVar.E0, g2i.e(-1, 76, 17));
                }
                hc2Var = yi8Var;
            }
        }
        return zo6.j(hc2Var, hc2Var, -1, -2);
    }
}
