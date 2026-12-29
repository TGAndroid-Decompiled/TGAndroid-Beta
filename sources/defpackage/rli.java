package defpackage;

import android.app.PendingIntent;
import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import java.util.ArrayList;
import java.util.List;
public final class rli implements Parcelable.Creator {
    public final byte a;

    public rli(byte b) {
        this.a = b;
    }

    @Override
    public final Object createFromParcel(Parcel parcel) {
        long j = 0;
        int i = 0;
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        String str = null;
        PendingIntent pendingIntent = null;
        ArrayList arrayList = null;
        String str2 = null;
        String str3 = null;
        switch (this.a) {
            case 0:
                int z3 = m0i.z(parcel);
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                boolean z8 = false;
                while (parcel.dataPosition() < z3) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c != 1) {
                        if (c != 2) {
                            if (c != 3) {
                                if (c != 4) {
                                    if (c != 5) {
                                        m0i.y(parcel, readInt);
                                    } else {
                                        z8 = m0i.n(parcel, readInt);
                                    }
                                } else {
                                    z7 = m0i.n(parcel, readInt);
                                }
                            } else {
                                z6 = m0i.n(parcel, readInt);
                            }
                        } else {
                            z5 = m0i.n(parcel, readInt);
                        }
                    } else {
                        z4 = m0i.n(parcel, readInt);
                    }
                }
                m0i.m(parcel, z3);
                return new pli(z4, z5, z6, z7, z8);
            case 1:
                int z9 = m0i.z(parcel);
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 != 2) {
                        if (c2 != 3) {
                            if (c2 != 4) {
                                if (c2 != 5) {
                                    if (c2 != 6) {
                                        m0i.y(parcel, readInt2);
                                    } else {
                                        i6 = m0i.u(parcel, readInt2);
                                    }
                                } else {
                                    j = m0i.w(parcel, readInt2);
                                }
                            } else {
                                i5 = m0i.u(parcel, readInt2);
                            }
                        } else {
                            i4 = m0i.u(parcel, readInt2);
                        }
                    } else {
                        i = m0i.u(parcel, readInt2);
                    }
                }
                m0i.m(parcel, z9);
                ?? obj = new Object();
                obj.a = i;
                obj.b = i4;
                obj.c = i5;
                obj.d = j;
                obj.e = i6;
                return obj;
            case 2:
                int z10 = m0i.z(parcel);
                long j2 = Long.MAX_VALUE;
                int i7 = 0;
                boolean z11 = false;
                String str4 = null;
                atg atgVar = null;
                while (parcel.dataPosition() < z10) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 != 1) {
                        if (c3 != 2) {
                            if (c3 != 3) {
                                if (c3 != 4) {
                                    if (c3 != 5) {
                                        m0i.y(parcel, readInt3);
                                    } else {
                                        atgVar = (atg) m0i.g(parcel, readInt3, atg.CREATOR);
                                    }
                                } else {
                                    str4 = m0i.h(parcel, readInt3);
                                }
                            } else {
                                z11 = m0i.n(parcel, readInt3);
                            }
                        } else {
                            i7 = m0i.u(parcel, readInt3);
                        }
                    } else {
                        j2 = m0i.w(parcel, readInt3);
                    }
                }
                m0i.m(parcel, z10);
                return new p66(j2, i7, z11, str4, atgVar);
            case 3:
                int z12 = m0i.z(parcel);
                String str5 = null;
                CommonWalletObject commonWalletObject = null;
                while (parcel.dataPosition() < z12) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 != 1) {
                        if (c4 != 2) {
                            if (c4 != 3) {
                                if (c4 != 4) {
                                    m0i.y(parcel, readInt4);
                                } else {
                                    commonWalletObject = (CommonWalletObject) m0i.g(parcel, readInt4, CommonWalletObject.CREATOR);
                                }
                            } else {
                                str5 = m0i.h(parcel, readInt4);
                            }
                        } else {
                            str = m0i.h(parcel, readInt4);
                        }
                    } else {
                        i3 = m0i.u(parcel, readInt4);
                    }
                }
                m0i.m(parcel, z12);
                return new b18(i3, str, str5, commonWalletObject);
            case 4:
                int z13 = m0i.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        m0i.y(parcel, readInt5);
                    } else {
                        m0i.n(parcel, readInt5);
                    }
                }
                m0i.m(parcel, z13);
                return new Object();
            case 5:
                int z14 = m0i.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        m0i.y(parcel, readInt6);
                    } else {
                        z2 = m0i.n(parcel, readInt6);
                    }
                }
                m0i.m(parcel, z14);
                return new cli(z2);
            case 6:
                int z15 = m0i.z(parcel);
                int i8 = 1000;
                long j3 = 0;
                int i9 = 1;
                int i10 = 1;
                bcg[] bcgVarArr = null;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    switch ((char) readInt7) {
                        case 1:
                            i9 = m0i.u(parcel, readInt7);
                            break;
                        case 2:
                            i10 = m0i.u(parcel, readInt7);
                            break;
                        case 3:
                            j3 = m0i.w(parcel, readInt7);
                            break;
                        case 4:
                            i8 = m0i.u(parcel, readInt7);
                            break;
                        case 5:
                            bcgVarArr = (bcg[]) m0i.k(parcel, readInt7, bcg.CREATOR);
                            break;
                        case 6:
                            m0i.n(parcel, readInt7);
                            break;
                        default:
                            m0i.y(parcel, readInt7);
                            break;
                    }
                }
                m0i.m(parcel, z15);
                return new LocationAvailability(i8, i9, i10, j3, bcgVarArr);
            case 7:
                try {
                    return x74.a(parcel.readInt());
                } catch (w74 e) {
                    throw new IllegalArgumentException(e);
                }
            case 8:
                int z16 = m0i.z(parcel);
                long j4 = Long.MAX_VALUE;
                long j5 = Long.MAX_VALUE;
                WorkSource workSource = new WorkSource();
                long j6 = 0;
                int i11 = 102;
                long j7 = 3600000;
                int i12 = Integer.MAX_VALUE;
                boolean z17 = false;
                int i13 = 0;
                int i14 = 0;
                boolean z18 = false;
                String str6 = null;
                atg atgVar2 = null;
                long j8 = 600000;
                float f = 0.0f;
                long j9 = -1;
                while (parcel.dataPosition() < z16) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 1:
                            i11 = m0i.u(parcel, readInt8);
                            break;
                        case 2:
                            j7 = m0i.w(parcel, readInt8);
                            break;
                        case 3:
                            j8 = m0i.w(parcel, readInt8);
                            break;
                        case 4:
                        default:
                            m0i.y(parcel, readInt8);
                            break;
                        case 5:
                            j4 = m0i.w(parcel, readInt8);
                            break;
                        case 6:
                            i12 = m0i.u(parcel, readInt8);
                            break;
                        case 7:
                            f = m0i.r(parcel, readInt8);
                            break;
                        case '\b':
                            j6 = m0i.w(parcel, readInt8);
                            break;
                        case '\t':
                            z17 = m0i.n(parcel, readInt8);
                            break;
                        case '\n':
                            j5 = m0i.w(parcel, readInt8);
                            break;
                        case 11:
                            j9 = m0i.w(parcel, readInt8);
                            break;
                        case '\f':
                            i13 = m0i.u(parcel, readInt8);
                            break;
                        case '\r':
                            i14 = m0i.u(parcel, readInt8);
                            break;
                        case 14:
                            str6 = m0i.h(parcel, readInt8);
                            break;
                        case 15:
                            z18 = m0i.n(parcel, readInt8);
                            break;
                        case 16:
                            workSource = (WorkSource) m0i.g(parcel, readInt8, WorkSource.CREATOR);
                            break;
                        case 17:
                            atgVar2 = (atg) m0i.g(parcel, readInt8, atg.CREATOR);
                            break;
                    }
                }
                m0i.m(parcel, z16);
                return new LocationRequest(i11, j7, j8, j6, j4, j5, i12, f, z17, j9, i13, i14, str6, z18, workSource, atgVar2);
            case 9:
                int z19 = m0i.z(parcel);
                String str7 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 != 2) {
                        if (c5 != 3) {
                            if (c5 != 4) {
                                m0i.y(parcel, readInt9);
                            } else {
                                str7 = m0i.h(parcel, readInt9);
                            }
                        } else {
                            i2 = m0i.u(parcel, readInt9);
                        }
                    } else {
                        str3 = m0i.h(parcel, readInt9);
                    }
                }
                m0i.m(parcel, z19);
                return new qw7(str3, i2, str7);
            case 10:
                int z20 = m0i.z(parcel);
                int i15 = 0;
                String str8 = null;
                String str9 = null;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            str8 = m0i.h(parcel, readInt10);
                            break;
                        case 2:
                            str9 = m0i.h(parcel, readInt10);
                            break;
                        case 3:
                            str10 = m0i.h(parcel, readInt10);
                            break;
                        case 4:
                            str11 = m0i.h(parcel, readInt10);
                            break;
                        case 5:
                            str12 = m0i.h(parcel, readInt10);
                            break;
                        case 6:
                            i15 = m0i.u(parcel, readInt10);
                            break;
                        case 7:
                            str13 = m0i.h(parcel, readInt10);
                            break;
                        default:
                            m0i.y(parcel, readInt10);
                            break;
                    }
                }
                m0i.m(parcel, z20);
                return new ui9(str8, str9, str10, str11, str12, i15, str13);
            case 11:
                int z21 = m0i.z(parcel);
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        m0i.y(parcel, readInt11);
                    } else {
                        str2 = m0i.h(parcel, readInt11);
                    }
                }
                m0i.m(parcel, z21);
                return new jf4(str2);
            case 12:
                int z22 = m0i.z(parcel);
                List list = LocationResult.b;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        m0i.y(parcel, readInt12);
                    } else {
                        list = m0i.l(parcel, readInt12, Location.CREATOR);
                    }
                }
                m0i.m(parcel, z22);
                return new LocationResult(list);
            case 13:
                int z23 = m0i.z(parcel);
                int i16 = 0;
                boolean z24 = false;
                boolean z25 = false;
                String str14 = null;
                String str15 = null;
                byte[] bArr = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    switch ((char) readInt13) {
                        case 1:
                            i16 = m0i.u(parcel, readInt13);
                            break;
                        case 2:
                            z24 = m0i.n(parcel, readInt13);
                            break;
                        case 3:
                            str14 = m0i.h(parcel, readInt13);
                            break;
                        case 4:
                            str15 = m0i.h(parcel, readInt13);
                            break;
                        case 5:
                            bArr = m0i.b(parcel, readInt13);
                            break;
                        case 6:
                            z25 = m0i.n(parcel, readInt13);
                            break;
                        default:
                            m0i.y(parcel, readInt13);
                            break;
                    }
                }
                m0i.m(parcel, z23);
                return new nhg(i16, z24, str14, str15, bArr, z25);
            case 14:
                int z26 = m0i.z(parcel);
                int i17 = -1;
                long j10 = 0;
                int i18 = 0;
                boolean z27 = false;
                int i19 = 0;
                qnh qnhVar = null;
                String str16 = null;
                tbh tbhVar = null;
                String str17 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt14 = parcel.readInt();
                    switch ((char) readInt14) {
                        case 1:
                            qnhVar = (qnh) m0i.g(parcel, readInt14, qnh.CREATOR);
                            break;
                        case 2:
                            j10 = m0i.w(parcel, readInt14);
                            break;
                        case 3:
                            i18 = m0i.u(parcel, readInt14);
                            break;
                        case 4:
                            str16 = m0i.h(parcel, readInt14);
                            break;
                        case 5:
                            tbhVar = (tbh) m0i.g(parcel, readInt14, tbh.CREATOR);
                            break;
                        case 6:
                            z27 = m0i.n(parcel, readInt14);
                            break;
                        case 7:
                            i17 = m0i.u(parcel, readInt14);
                            break;
                        case '\b':
                            i19 = m0i.u(parcel, readInt14);
                            break;
                        case '\t':
                            str17 = m0i.h(parcel, readInt14);
                            break;
                        default:
                            m0i.y(parcel, readInt14);
                            break;
                    }
                }
                m0i.m(parcel, z26);
                return new hni(qnhVar, j10, i18, str16, tbhVar, z27, i17, i19, str17);
            case 15:
                int z28 = m0i.z(parcel);
                boolean z29 = false;
                while (parcel.dataPosition() < z28) {
                    int readInt15 = parcel.readInt();
                    char c6 = (char) readInt15;
                    if (c6 != 1) {
                        if (c6 != 2) {
                            if (c6 != 3) {
                                m0i.y(parcel, readInt15);
                            } else {
                                z29 = m0i.n(parcel, readInt15);
                            }
                        } else {
                            z = m0i.n(parcel, readInt15);
                        }
                    } else {
                        arrayList = m0i.l(parcel, readInt15, LocationRequest.CREATOR);
                    }
                }
                m0i.m(parcel, z28);
                return new el6(arrayList, z, z29);
            default:
                int z30 = m0i.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        m0i.y(parcel, readInt16);
                    } else {
                        pendingIntent = (PendingIntent) m0i.g(parcel, readInt16, PendingIntent.CREATOR);
                    }
                }
                m0i.m(parcel, z30);
                ?? obj2 = new Object();
                obj2.a = pendingIntent;
                return obj2;
        }
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new pli[i];
            case 1:
                return new pii[i];
            case 2:
                return new p66[i];
            case 3:
                return new b18[i];
            case 4:
                return new bli[i];
            case 5:
                return new cli[i];
            case 6:
                return new LocationAvailability[i];
            case 7:
                return new x74[i];
            case 8:
                return new LocationRequest[i];
            case 9:
                return new qw7[i];
            case 10:
                return new ui9[i];
            case 11:
                return new jf4[i];
            case 12:
                return new LocationResult[i];
            case 13:
                return new nhg[i];
            case 14:
                return new hni[i];
            case 15:
                return new el6[i];
            default:
                return new ec8[i];
        }
    }
}
